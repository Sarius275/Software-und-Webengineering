package quizzer.controller;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;

@Controller
public class FragenAnsichtController {

    @GetMapping("/fragen-ansicht")
    public String fragenAnsichtPage(Model model) {
        model.addAttribute("catalogTitle", "Beispiel Fragenkatalog");
        List<String> questions = List.of("Frage 1: huh?", "Frage 2: where..?");
        model.addAttribute("questions", questions);
        return "Fragenkatalog_Ansicht";
    }
}
