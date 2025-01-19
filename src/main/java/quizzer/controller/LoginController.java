//Simon & Erik
package quizzer.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import quizzer.model.AngemeldeterBenutzer;
import quizzer.service.AngemeldeterBenutzerService;

@Controller
public class LoginController {

    @Autowired
    private AngemeldeterBenutzerService angemeldeterBenutzerService;

    public LoginController(AngemeldeterBenutzerService angemeldeterBenutzerService) {
        this.angemeldeterBenutzerService = angemeldeterBenutzerService;
    }

    @GetMapping("/login")
    public String showLogin() {
        return "Login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String benutzername, @RequestParam String password, Model model) {
        AngemeldeterBenutzer benutzer = angemeldeterBenutzerService.getAngemeldeterBenutzerByBenutzername(benutzername);
        if (benutzer == null) {
            model.addAttribute("error", "Ungültige Anmeldedaten");
            return "Login";
        }
        if (!angemeldeterBenutzerService.authenticate(benutzer, password)) {
            model.addAttribute("error", "Ungültige Anmeldedaten");
            return "Login";
        }
        angemeldeterBenutzerService.login(benutzer, password);
        return "redirect:/";
    }
}
