package quizzer.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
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
            @RequestParam(value = "benutzerId", required = false) Long benutzerId, // Benutzer-ID als Parameter
            Model model) {

        if (benutzerId == null) {
            model.addAttribute("error", "Ungültige Benutzer-ID");
            return "redirect:/?error=missingId";
        }
        // Alle Statistiken für den angegebenen Benutzer abrufen
        List<Statistik> statistiken = statistikService.getStatistikenByBenutzerId(benutzerId);

        if (statistiken.isEmpty()) {
            model.addAttribute("message", "Keine Statistiken gefunden.");
        } else {
            model.addAttribute("statistiken", statistiken);  // Statistiken ins Model einfügen
        }

        return "Statistik";  // Die Statistik-Seite anzeigen
    }
}
