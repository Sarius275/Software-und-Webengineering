//Simon
package quizzer.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import quizzer.service.QuizService;

@Controller
public class Quiz_SpielendeController {

    @Autowired
    private QuizService quizService;

    public Quiz_SpielendeController(QuizService quizService) {
        this.quizService = quizService;
    }

    @GetMapping("/quiz_spielende")
    public String quizSpielende(Model model, HttpSession session) {
        // Punktestände und Ergebnisse aus der Session abrufen
        int player1Score = quizService.getPlayer1Score(session);
        int player2Score = quizService.getPlayer2Score(session); // Nur für Multiplayer relevant
        String spielmodus = quizService.getSpielmodus(session);

        // Daten für das Template verfügbar machen
        model.addAttribute("player1Score", player1Score);
        model.addAttribute("player2Score", player2Score);
        model.addAttribute("spielmodus", spielmodus);

        // Passende View (HTML-Template) zurückgeben
        return "Quiz_Spielende";
    }
}