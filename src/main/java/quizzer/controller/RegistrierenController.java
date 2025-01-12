package quizzer.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class RegistrierenController {

    @GetMapping("/registrieren")
    public String showRegistrieren() {
        return "Registrieren";
    }

    @PostMapping("/registrieren")
    public String registrieren(@RequestParam String username, @RequestParam String password, @RequestParam String email) {
        // Logik zum registrieren fehlt
        return "redirect:/";
    }
}
