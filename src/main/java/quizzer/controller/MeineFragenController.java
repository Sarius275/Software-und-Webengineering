package quizzer.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MeineFragenController {

    @GetMapping("/meine_fragen")
    public String meineFragen() {
        // HTML aus dem Ordner templates
        return "Meine_Fragen";
    }
}
