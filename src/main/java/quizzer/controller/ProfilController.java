//Simon
package quizzer.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import quizzer.model.AngemeldeterBenutzer;
import quizzer.model.Benutzer;
import quizzer.service.AngemeldeterBenutzerService;
import quizzer.service.BenutzerService;

@Controller
public class ProfilController {

    @Autowired
    private BenutzerService benutzerService;

    @Autowired
    private AngemeldeterBenutzerService angemeldeterBenutzerService;

    public ProfilController(BenutzerService benutzerService, AngemeldeterBenutzerService angemeldeterBenutzerService) {
        this.benutzerService = benutzerService;
        this.angemeldeterBenutzerService = angemeldeterBenutzerService;
    }

    @GetMapping("/profil_ansicht")
    public String profilSeite(@RequestParam(value = "benutzerId", required = false) Long benutzerId, Model model) {
        if (benutzerId == null) {
            model.addAttribute("error", "Benutzer id is null");
            return "redirect:/?error=missingId";
        }
        Benutzer benutzer = benutzerService.getBenutzerById(benutzerId);

        if (benutzer == null) {
            model.addAttribute("error", "Benutzer wurde nicht gefunden.");
            return "redirect:/?error=userNotFound";
        }
        // Benutzerinformationen an das Modell übergeben
        model.addAttribute("benutzer", benutzer);
        return "Profil_Ansicht";
    }

    @PostMapping("/profil_update")
    public String updateProfil(
            @RequestParam("benutzerId") long benutzerId,
            @RequestParam("email") String email,
            @RequestParam("password") String password,
            Model model) {

        AngemeldeterBenutzer benutzer = angemeldeterBenutzerService.getAngemeldeterBenutzerById(benutzerId);
        if (benutzer == null) {
            model.addAttribute("error", "Benutzer wurde nicht gefunden.");
            return "redirect:/?error=userNotFound";
        }

        // Benutzerdaten aktualisieren
        benutzer.setEmail(email);
        if (password != null && !password.isEmpty()) {
            benutzer.setPassword(password); // Passwort setzen
        }

        angemeldeterBenutzerService.saveAngemeldeterBenutzer(benutzer);
        model.addAttribute("message", "Profil erfolgreich aktualisiert.");
        model.addAttribute("benutzer", benutzer);

        return "Profil_Ansicht";
    }
}
