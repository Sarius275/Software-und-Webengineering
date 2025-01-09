package quizzer;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;

@Controller
public class FragenAnsichtController {

    @GetMapping("/fragen-ansicht")
    public String fragenAnsichtPage(Model model) {
        // Example Data for questions
        model.addAttribute("catalogTitle", "Beispiel Fragenkatalog");
        List<String> questions = List.of("Frage 1: Was ist 2+2?", "Frage 2: Wer entdeckte Amerika?", "Frage 3: Was ist die Hauptstadt von Frankreich?");
        model.addAttribute("questions", questions);
        return "Fragenkatalog_Ansicht";
    }
}
