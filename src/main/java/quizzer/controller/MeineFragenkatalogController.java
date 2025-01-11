package quizzer.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MeineFragenkatalogController {

    @GetMapping("/meine_fragenkataloge")
    public String meineFragenkataloge() {

        return "Meine_Fragenkataloge";
    }
}
