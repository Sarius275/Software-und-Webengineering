package quizzer;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;

public class QuizSpielenController {

    @Controller
    public class QuizSpielenController {

        @GetMapping("/quiz-spielen")
        public String quizSpielenPage(Model model) {
            model.addAttribute("question", "Was ist die Hauptstadt von Deutschland?");
            List<String> answers = List.of("Berlin", "München", "Hamburg", "Frankfurt");
            model.addAttribute("answers", answers);
            return "Quiz_spielen";
        }
    }
}