//Simon
package quizzer.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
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
        if (angemeldeterBenutzerService.login(angemeldeterBenutzerService.getAngemeldeterBenutzerByBenutzername(benutzername), password)) {
            return "redirect:/";
        } else {
            model.addAttribute("error", "Invalid credentials");
            return "Login";
        }
    }

}
