package quizzer.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class Quiz_SpielendeController {

    @GetMapping("/quiz-spielende")
    public String showQuizSpielende() {
        return "Quiz_Spielende"; // Lädt die Quiz_Spielende.html-Seite
    }
}
