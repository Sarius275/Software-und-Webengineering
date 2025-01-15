package quizzer.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import quizzer.model.*;
import quizzer.service.QuizService;
import quizzer.service.StatistikService;

@Controller
public class QuizSpielenController {

    @Autowired
    private QuizService quizService;
    @Autowired
    private StatistikService statistikService;

    public QuizSpielenController(QuizService quizService) {
        this.quizService = quizService;
    }

    @PostMapping("/quiz_spielen")
    public String startQuiz(@RequestParam("spielmodus") String spielmodus,
                            @RequestParam("fragenkatalogId") long katalogId,
                            Model model, HttpSession session) {
        try {
            quizService.initQuiz(spielmodus, katalogId, session);
            Frage startFrage = quizService.getCurrentQuestion(session);

            model.addAttribute("question", startFrage.getFrage());
            model.addAttribute("answers", startFrage.getAntworten());
            model.addAttribute("player", spielmodus.equals("Multiplayer") ? "Spieler 1 ist dran" : null);
            model.addAttribute("spielmodus", spielmodus);

            return "Quiz_spielen";
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            return "redirect:/quiz_suche";
        }
    }

    @PostMapping("/quiz_beantworten")
    public String processAnswer(@RequestParam("answer") String answer,
                                @RequestParam("quizId") long quizId,
                                Model model, HttpSession session) {
        try {
            if (quizService.processAnswer(answer, session)) {
                Statistik statistik = quizService.createStatistikForQuiz(quizId, (Integer) session.getAttribute("player1Score"), quizService.getQuizById(quizId).getFragenkatalog().getFragen().size(), (Integer) session.getAttribute("player1Score"), (Benutzer) session.getAttribute("AngemeldeterBenutzer"));
                statistikService.saveStatistik(statistik);
                return "redirect:/quiz_spielende"; // Weiterleitung, wenn Quiz beendet ist
            }

            Frage nextFrage = quizService.getCurrentQuestion(session);
            model.addAttribute("question", nextFrage.getFrage());
            model.addAttribute("answers", nextFrage.getAntworten());
            model.addAttribute("player", quizService.getCurrentPlayerText(session));

            return "Quiz_spielen";
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            return "redirect:/quiz_suche";
        }
    }
}