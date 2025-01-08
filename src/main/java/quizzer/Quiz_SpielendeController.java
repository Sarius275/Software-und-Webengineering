package quizzer;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

public class Quiz_SpielendeController {

    @GetMapping("/quiz-spielende")
    public String showQuizSpielende() {
        return "Quiz_Spielende"; // Lädt die Quiz_Spielende.html-Seite
    }
}
