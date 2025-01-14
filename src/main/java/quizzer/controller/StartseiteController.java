package quizzer.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import quizzer.model.Gast;

@Controller
public class StartseiteController {

    @GetMapping("/")
    public String showStartseite(HttpSession session) {
        // Überprüfen, ob ein Benutzer bereits in der Sitzung gespeichert ist
        if (session.getAttribute("benutzer") == null) {
            // Wenn kein Benutzer in der Sitzung ist, erstelle einen Gast-Benutzer
            Gast gast = new Gast();
            gast.setBenutzername("Gast");
            session.setAttribute("loggedInBenutzer", gast);
        }

        return "Startseite";
    }
}
