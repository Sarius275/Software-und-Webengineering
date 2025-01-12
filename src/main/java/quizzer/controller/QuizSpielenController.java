package quizzer.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import quizzer.model.Fragenkatalog;
import quizzer.model.Frage;
import quizzer.service.QuizService;
import java.util.Collections;
import java.util.List;

@Controller
public class QuizSpielenController {

    @Autowired
    private QuizService quizService;

    private int currentQuestionIndex = 0;
    private int player1Score = 0;
    private int player2Score = 0;
    private boolean isMultiplayer = false;
    private boolean isPlayer1Turn = true;

    private List<Frage> fragen;

    @PostMapping("/quiz_spielen")
    public String startQuiz(
            @RequestParam("spielmodus") String spielmodus,
            @RequestParam("katalogId") long katalogId,
            Model model) {

        Fragenkatalog katalog = quizService.getFragenkatalogById(katalogId);
        if (katalog == null) {
            model.addAttribute("error", "Fragenkatalog nicht gefunden.");
            return "redirect:/quiz_suche";
        }

        fragen = katalog.getFragen();
        Collections.shuffle(fragen);

        currentQuestionIndex = 0;
        player1Score = 0;
        player2Score = 0;
        isMultiplayer = "Multiplayer".equals(spielmodus);
        isPlayer1Turn = true;

        model.addAttribute("question", fragen.get(currentQuestionIndex).getFrage());
        model.addAttribute("answers", fragen.get(currentQuestionIndex).getAntworten());
        model.addAttribute("player", isMultiplayer ? "Spieler 1 ist dran" : null);
        model.addAttribute("spielmodus", spielmodus);
        return "Quiz_spielen";
    }

    @PostMapping("/quiz_beantworten")
    public String processAnswer(
            @RequestParam("answer") String answer,
            Model model) {

        Frage currentQuestion = fragen.get(currentQuestionIndex);

        boolean isCorrect = currentQuestion.getAntworten().get(0).equals(answer);
        if (isMultiplayer) {
            if (isPlayer1Turn) {
                if (isCorrect) player1Score++;
                isPlayer1Turn = false;
                model.addAttribute("player", "Spieler 2 ist dran");
            } else {
                if (isCorrect) player2Score++;
                isPlayer1Turn = true;
                currentQuestionIndex++;
            }
        } else {
            if (isCorrect) player1Score++;
            currentQuestionIndex++;
        }

        if (currentQuestionIndex >= fragen.size()) {
            model.addAttribute("player1Score", player1Score);
            model.addAttribute("player2Score", isMultiplayer ? player2Score : null);
            return "redirect:/quiz_spielende";
        }

        model.addAttribute("question", fragen.get(currentQuestionIndex).getFrage());
        model.addAttribute("answers", fragen.get(currentQuestionIndex).getAntworten());
        model.addAttribute("player", isMultiplayer && isPlayer1Turn ? "Spieler 1 ist dran" : "Spieler 2 ist dran");
        return "Quiz_spielen";
    }
}
