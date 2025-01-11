package quizzer.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ProfilController {

    @GetMapping("/profil_ansicht")
    public String profilSeite() {
        // Gibt die HTML-Seite "Profil_Ansicht.html" aus dem Ordner "templates" zurück
        return "Profil_Ansicht";
    }
}
