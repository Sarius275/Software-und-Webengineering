//Simon
package quizzer.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import quizzer.model.Benutzer;
import quizzer.model.Statistik;
import quizzer.service.StatistikService;

import java.util.List;

@Controller
public class StatistikController {

    @Autowired
    private StatistikService statistikService;

    public StatistikController(StatistikService statistikService) {
        this.statistikService = statistikService;
    }

    // Zeigt alle Statistiken eines bestimmten Benutzers
    @GetMapping("/statistik")
    public String showStatistiken(
            Model model, HttpSession httpSession) {

        Benutzer benutzer = (Benutzer) httpSession.getAttribute("AngemeldeterBenutzer");
        if (benutzer == null) {
            model.addAttribute("error", "Ungültige Benutzer-ID");
            return "redirect:/?error=userNotFound";
        }
        // Alle Statistiken für den angegebenen Benutzer abrufen
        List<Statistik> statistiken = statistikService.getStatistikenByBenutzerId(benutzer.getId());

        if (statistiken.isEmpty()) {
            model.addAttribute("message", "Keine Statistiken gefunden.");
        } else {
            model.addAttribute("statistiken", statistiken);  // Statistiken ins Model einfügen
        }

        return "Statistik";  // Die Statistik-Seite anzeigen
    }
}
