//Simon, Omar

package quizzer.controller;

import jakarta.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import quizzer.model.Benutzer;
import quizzer.model.Frage;
import quizzer.model.Statistik;
import quizzer.service.QuizService;
import quizzer.service.StatistikService;

@Controller
public class QuizSpielenController {

    private static final Logger logger = LoggerFactory.getLogger(QuizSpielenController.class);

    @Autowired
    private QuizService quizService;

    @Autowired
    private StatistikService statistikService;

    public QuizSpielenController(QuizService quizService) {
        this.quizService = quizService;
    }


    @GetMapping("/quiz_spielen")
    public String quizSpielenView(Model model, HttpSession session) {
        try {
            Frage currentFrage = quizService.getCurrentQuestion(session);
            model.addAttribute("question", currentFrage.getFrage());
            model.addAttribute("answers", currentFrage.getAntworten());
            model.addAttribute("player", quizService.getCurrentPlayerText(session));

            return "Quiz_spielen"; // Thymeleaf-Template
        } catch (Exception e) {
            logger.error("Fehler in quizSpielenView: {}", e.getMessage());
            return "redirect:/quiz_spielende";
        }
    }

    @PostMapping("/quiz_spielen")
    public String startQuiz(@RequestParam("spielmodus") String spielmodus,
                            @RequestParam("fragenkatalogId") long katalogId,
                            Model model, HttpSession session) {
        logger.info("Starte Quiz mit Spielmodus: {} und Fragenkatalog-ID: {}", spielmodus, katalogId);
        try {
            quizService.initQuiz(spielmodus, katalogId, session);
            Frage startFrage = quizService.getCurrentQuestion(session);

            model.addAttribute("question", startFrage.getFrage());
            model.addAttribute("answers", startFrage.getAntworten());
            model.addAttribute("player", spielmodus.equals("Multiplayer") ? "Spieler 1 ist dran" : null);

            return "Quiz_spielen";
        } catch (IllegalArgumentException e) {
            logger.error("Fehler beim Starten des Quiz: {}", e.getMessage());
            model.addAttribute("error", e.getMessage());
            return "redirect:/quiz_suche";
        }
    }


    @PostMapping("/quiz_beantworten")
    public String processAnswer(@RequestParam("answer") String answer,
                                @RequestParam("quizId") long quizId,
                                Model model, HttpSession session) {
        logger.info("Verarbeite Antwort für Quiz-ID: {}", quizId);

        if (answer == null || answer.isEmpty()) {
            model.addAttribute("error", "Die Antwort darf nicht leer sein.");
            return "redirect:/quiz_spielen";
        }

        try {
            boolean quizBeendet = quizService.processAnswer(answer, session);
            if (quizBeendet) {
                int player1Score = quizService.getPlayer1Score(session);
                int totalQuestions = quizService.getQuizById(quizId).getFragenkatalog().getFragen().size();
                int korrekteAntworten = player1Score;

                Benutzer benutzer = (Benutzer) session.getAttribute("AngemeldeterBenutzer");
                Statistik statistik = quizService.createStatistikForQuiz(
                        quizId,
                        player1Score,
                        totalQuestions,
                        korrekteAntworten,
                        benutzer
                );
                statistikService.saveStatistik(statistik);

                return "redirect:/quiz_spielende";
            } else {
                // Nächste Frage laden
                Frage nextFrage = quizService.getCurrentQuestion(session);
                model.addAttribute("question", nextFrage.getFrage());
                model.addAttribute("answers", nextFrage.getAntworten());
                model.addAttribute("player", quizService.getCurrentPlayerText(session));
                model.addAttribute("quizId", quizId);

                return "Quiz_spielen";
            }
        } catch (IllegalArgumentException e) {
            logger.error("Fehler beim Verarbeiten der Antwort: {}", e.getMessage());
            model.addAttribute("error", e.getMessage());
            return "redirect:/quiz_spielen";
        }
    }
}

