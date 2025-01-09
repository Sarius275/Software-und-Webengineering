package quizzer;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
public class QuizSucheController {

    @GetMapping("/quiz-suche")
    public String quizSuchePage(@RequestParam(value = "search", required = false) String search, Model model) {
        List<String> kataloge = new ArrayList<>();

        // Example Data - Replace with service call
        kataloge.add("Mathematik Grundlagen");
        kataloge.add("Biologie Fragen");
        kataloge.add("Geschichte Tests");

        if (search != null && !search.isEmpty()) {
            kataloge.removeIf(k -> !k.toLowerCase().contains(search.toLowerCase()));
        }

        model.addAttribute("kataloge", kataloge);
        return "Quiz_Suche";
    }
}