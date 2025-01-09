package quizzer;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;

    @Controller
    public class QuizSpielenController {

        @GetMapping("/Quiz_spielen")
        public String QuizSpielen(Model model) {
            model.addAttribute("question", "what is your favorite game");
            List<String> answers = List.of("DOOM", "DOOM", "DOOM", "DOOM");
            model.addAttribute("answers", answers);
            return "Quiz_spielen";
        }
    }
}