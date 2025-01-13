package quizzer.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class Fragenkatalog_AnsichtController {

    @GetMapping("/fragenkatalog_ansicht")
    public String fragenkatalogAnsicht() {
        return "Fragenkatalog_Ansicht";
    }
}
