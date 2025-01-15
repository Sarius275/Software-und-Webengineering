//Simon & Erik
package quizzer.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class StartseiteController {

    public StartseiteController() {
    }

    @GetMapping("/")
    public String showStartseite(@RequestParam(value = "error", required = false) String error, Model model) {
        // Überprüfen, ob ein Benutzer bereits in der Sitzung gespeichert ist
        if ("userNotFound".equals(error)) {
            model.addAttribute("errorMessage", "Benutzer wurde nicht gefunden.");
        }

        return "Startseite";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}
