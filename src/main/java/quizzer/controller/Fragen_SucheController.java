package quizzer.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import quizzer.model.Frage;
import quizzer.service.FrageService;
import quizzer.service.FragenkatalogService;

import java.util.List;

@Controller
public class Fragen_SucheController {

    @Autowired
    private FrageService frageService;

    @Autowired
    private FragenkatalogService fragenkatalogService;

    @GetMapping("/frage_zu_katalog_auswaehlen")
    public String frageZuKatalogAuswaehlen(@RequestParam("katalogId") Long katalogId, Model model) {
        // Alle Fragen aus der Datenbank laden
        List<Frage> alleFragen = frageService.getAlleFragen();

        // Zur Ansicht hinzufügen
        model.addAttribute("alleFragen", alleFragen);
        model.addAttribute("katalogId", katalogId);

        return "frage_zu_katalog_auswaehlen";
    }

    @PostMapping("/frage_hinzufuegen")
    public String addFrageToFragenkatalog(@RequestParam("fragenkatalogId") Long katalogId,
                                          @RequestParam("frageId") Long frageId) {
        // Frage zu einem Katalog hinzufügen
        fragenkatalogService.addFrageToFragenkatalog(katalogId, frageId);

        // Zurück zur Detailansicht des Katalogs
        return "redirect:/fragenkatalog_ansicht?katalogId=" + katalogId;
    }
}
