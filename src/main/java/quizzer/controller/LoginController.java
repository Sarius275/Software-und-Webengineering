//Simon & Erik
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
public class LoginController {

    @Autowired
    AngemeldeterBenutzerService angemeldeterBenutzerService;

    public LoginController(AngemeldeterBenutzerService angemeldeterBenutzerService) {
        this.angemeldeterBenutzerService = angemeldeterBenutzerService;
    }

    @GetMapping("/login")
    public String showLogin() {
        return "Login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String benutzername, @RequestParam String password, Model model) {
        System.out.println("Login attempt for: " + benutzername);
        AngemeldeterBenutzer benutzer = angemeldeterBenutzerService.getAngemeldeterBenutzerByBenutzername(benutzername);
        if (benutzer == null) {
            System.out.println("Benutzer nicht gefunden.");
            model.addAttribute("error", "Ungültige Anmeldedaten");
            return "Login";
        }
        if (!angemeldeterBenutzerService.authenticate(benutzer, password)) {
            System.out.println("Passwort falsch.");
            model.addAttribute("error", "Ungültige Anmeldedaten");
            return "Login";
        }
        System.out.println("Login erfolgreich.");
        angemeldeterBenutzerService.login(benutzer, password);
        return "redirect:/";
    }

}