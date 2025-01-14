package quizzer.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import quizzer.model.Fragenkatalog;
import quizzer.service.AngemeldeterBenutzerService;
import quizzer.service.FragenkatalogService;

@Controller
public class Fragenkatalog_AnsichtController {

    private FragenkatalogService fragenkatalogService;
    private AngemeldeterBenutzerService angemeldeterBenutzerService;

    @GetMapping("/fragenkatalog-ansicht")
    public String fragenkatalogAnsicht() {
        return "Fragenkatalog_Ansicht";
    }
}
