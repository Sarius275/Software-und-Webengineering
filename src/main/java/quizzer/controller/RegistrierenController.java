//Simon
package quizzer.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import quizzer.model.AngemeldeterBenutzer;
import quizzer.service.AngemeldeterBenutzerService;

@Controller
public class RegistrierenController {

    @Autowired
    private AngemeldeterBenutzerService angemeldeterBenutzerService;

    public RegistrierenController(AngemeldeterBenutzerService angemeldeterbenutzerService) {
        this.angemeldeterBenutzerService = angemeldeterbenutzerService;
    }

    @GetMapping("/registrieren")
    public String showRegistrieren() {
        return "Registrieren";
    }

    @PostMapping("/registrieren")
    public String registrieren(
            @RequestParam String benutzername,
            @RequestParam String password,
            @RequestParam String email,
            Model model) {

        // Überprüfen, ob der Benutzername bereits existiert
        if (angemeldeterBenutzerService.getAllAngemeldeteBenutzer().stream().anyMatch(b -> b.getBenutzername().equals(benutzername))) {
            model.addAttribute("error", "Der Benutzername ist bereits vergeben.");
            return "Registrieren";
        }

        // Neuen Benutzer erstellen
        AngemeldeterBenutzer neuerBenutzer = new AngemeldeterBenutzer();
        neuerBenutzer.setBenutzername(benutzername);
        neuerBenutzer.setPassword(password);
        neuerBenutzer.setEmail(email);

        // Benutzer speichern
        angemeldeterBenutzerService.saveAngemeldeterBenutzer(neuerBenutzer);
        angemeldeterBenutzerService.login(neuerBenutzer, neuerBenutzer.getPassword());
        return "redirect:/login";
    }
}
