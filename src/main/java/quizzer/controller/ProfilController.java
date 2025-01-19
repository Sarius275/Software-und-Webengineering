//Simon
package quizzer.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import quizzer.model.AngemeldeterBenutzer;
import quizzer.service.AngemeldeterBenutzerService;

@Controller
public class ProfilController {

    @Autowired
    private AngemeldeterBenutzerService angemeldeterBenutzerService;

    public ProfilController(AngemeldeterBenutzerService angemeldeterBenutzerService) {
        this.angemeldeterBenutzerService = angemeldeterBenutzerService;
    }

    @GetMapping("/profil_ansicht")
    public String profilSeite(Model model, HttpSession httpSession) {
        AngemeldeterBenutzer benutzer = (AngemeldeterBenutzer) httpSession.getAttribute("AngemeldeterBenutzer");

        if (benutzer == null) {
            model.addAttribute("error", "Benutzer wurde nicht gefunden.");
            return "redirect:/?error=userNotFound";
        }
        // Benutzerinformationen an das Modell übergeben
        model.addAttribute("benutzer", benutzer);
        return "Profil_Ansicht";
    }

    @PostMapping("/profil_update")
    public String updateProfil(HttpSession httpSession,
                               @RequestParam("email") String email,
                               @RequestParam("password") String password,
                               Model model) {

        AngemeldeterBenutzer benutzer = (AngemeldeterBenutzer) httpSession.getAttribute("AngemeldeterBenutzer");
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

        return "redirect:/profil_ansicht";
    }

    @PostMapping("/benutzer/delete")
    public String deleteBenutzer(@RequestParam Long benutzerId) {
        angemeldeterBenutzerService.deleteAngemeldeterBenutzer(benutzerId);
        return "redirect:/";
    }
}
