//Simon & Erik
package quizzer.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import quizzer.model.AngemeldeterBenutzer;
import quizzer.model.Frage;
import quizzer.model.Fragenkatalog;
import quizzer.service.FrageService;
import quizzer.service.FragenkatalogService;

import java.util.ArrayList;
import java.util.List;

@Controller
public class FragenAnsichtController {

    @Autowired
    private FragenkatalogService fragenkatalogService;
    @Autowired
    private FrageService frageService;

    public FragenAnsichtController(FrageService frageService, FragenkatalogService fragenkatalogService) {
        this.frageService = frageService;
        this.fragenkatalogService = fragenkatalogService;
    }

    @GetMapping("/fragen_ansicht")
    public String fragenAnsichtPage(
            @RequestParam(value = "id", required = false) Long id,
            Model model, HttpSession httpSession, @RequestParam(value = "fragenkatalogId") Long katalogId) {
        model.addAttribute("fragenkatalogId", katalogId);
        AngemeldeterBenutzer benutzer = (AngemeldeterBenutzer) httpSession.getAttribute("AngemeldeterBenutzer");

        if (benutzer == null) {
            model.addAttribute("error", "Benutzer wurde nicht gefunden.");
            return "redirect:/?error=userNotFound";
        }

        Frage frage;
        if (id != null) {
            // Wenn eine ID übergeben wird, versuche, die Frage aus der Datenbank zu holen
            frage = frageService.getFrageById(id);
            if (frage != null && frage.getAntworten() == null) {
                frage.setAntworten(new ArrayList<>());
            }
        } else {
            // Wenn keine ID übergeben wird, erstelle eine neue, leere Frage
            frage = new Frage();
            frage.setAntworten(new ArrayList<>()); // Leere Liste mit 4 Einträgen
        }

        model.addAttribute("frage", frage != null ? frage : new Frage());
        return "Fragen_Ansicht";
    }

    @PostMapping("/fragen_speichern")
    public String speichernFrage(
            @RequestParam(value = "id", required = false) Long id,
            @RequestParam("frage") String frageText,
            @RequestParam(value = "antwortA") String antwortA,
            @RequestParam(value = "antwortB") String antwortB,
            @RequestParam(value = "antwortC") String antwortC,
            @RequestParam(value = "antwortD") String antwortD,
            @RequestParam(value = "fragenkatalogId", required = false) Long fragenkatalogId) {

        // Antworten erstellen und hinzufügen
        List<String> antworten = new ArrayList<>();
        antworten.add(antwortA);  // Erste Antwort ist die richtige
        antworten.add(antwortB);
        antworten.add(antwortC);
        antworten.add(antwortD);

        // Frage erstellen oder aktualisieren
        Frage frage = (id != null) ? frageService.getFrageById(id) : new Frage();
        frage.setFrage(frageText);
        frage.setAntworten(antworten);

        // Frage speichern
        frageService.saveFrage(frage);

        // Falls die Frage einem Fragenkatalog hinzugefügt werden soll
        if (fragenkatalogId != null) {
            Fragenkatalog katalog = fragenkatalogService.getFragenkatalogById(fragenkatalogId);
            if (katalog != null) {
                katalog.getFragen().add(frage);
                fragenkatalogService.saveFragenkatalog(katalog);
            }
        }

        // Rückleitung
        if (fragenkatalogId != null) {
            return "redirect:/fragenkatalog_ansicht?fragenkatalogId=" + fragenkatalogId;
        }
        return "redirect:/meine_fragen";
    }
}
