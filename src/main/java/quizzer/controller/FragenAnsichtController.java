package quizzer.controller;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import quizzer.model.Frage;
import quizzer.serviceImplementation.FrageServiceImpl;

import java.util.List;

@Controller
public class FragenAnsichtController {

    private FrageServiceImpl frageService;

    @GetMapping("/fragen-ansicht")
    public String fragenAnsichtPage(Model model) {
        Frage betrachteteFrage = frageService.getFrageById(1); //Test. Hier muss später eine variable stehen weiß nur noch nicht wie man daran kommen soll

        model.addAttribute("catalogTitle", "Beispiel Fragenkatalog");
        model.addAttribute("questions");
        return "Fragenkatalog_Ansicht";
    }
}
