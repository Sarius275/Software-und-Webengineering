package quizzer.controller;

import jakarta.servlet.http.HttpSession;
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

    @GetMapping("/login")
    public String showLogin() {
        return "Login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String benutzername, @RequestParam String password, Model model, @RequestParam HttpSession session) {
        if (angemeldeterBenutzerService.authenticate(angemeldeterBenutzerService.getAngemeldeterBenutzerByBenutzername(benutzername), password)) {
            angemeldeterBenutzerService.login(angemeldeterBenutzerService.getAngemeldeterBenutzerByBenutzername(benutzername), password);
            session.setAttribute("loggedInBenutzer", angemeldeterBenutzerService.getAngemeldeterBenutzerByBenutzername(benutzername));
            return "redirect:/";
        } else {
            model.addAttribute("error", "Invalid credentials");
            return "Login";
        }
    }

}
