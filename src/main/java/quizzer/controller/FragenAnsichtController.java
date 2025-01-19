//Simon, Erik , Omar
package quizzer.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import quizzer.model.AngemeldeterBenutzer;
import quizzer.model.Frage;
import quizzer.model.Fragenkatalog;
import quizzer.service.FrageService;
import quizzer.service.FragenkatalogService;

import java.util.ArrayList;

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
            Model model,
            HttpSession httpSession) {
        AngemeldeterBenutzer benutzer =
                (AngemeldeterBenutzer) httpSession.getAttribute("AngemeldeterBenutzer");

        if (benutzer == null) {
            model.addAttribute("error", "Benutzer wurde nicht gefunden.");
            return "redirect:/?error=userNotFound";
        }

        Frage frage;
        if (id != null) {
            frage = frageService.getFrageById(id);
            if (frage == null) {
                frage = new Frage();
                frage.setAntworten(new ArrayList<>());
            } else {
                if (frage.getAntworten() == null) {
                    frage.setAntworten(new ArrayList<>());
                }
            }
        } else {
            frage = new Frage();
            frage.setAntworten(new ArrayList<>());
        }

        model.addAttribute("frage", frage);
        return "Fragen_Ansicht";
    }

    @PostMapping("/fragen_speichern")
    public String speichernFrage(
            @RequestParam(value = "id", required = false) Long id,
            @RequestParam("frage") String frageText,
            @RequestParam("antworten") java.util.List<String> antworten,
            @RequestParam(value = "fragenkatalogId", required = false) Long fragenkatalogId,
            HttpSession session) {

        if (antworten.size() != 4) {
            throw new IllegalArgumentException("Es müssen genau 4 Antworten angegeben werden.");
        }

        Frage frage;
        if (id != null && id > 0) {
            frage = frageService.getFrageById(id);
            if (frage == null) {
                frage = new Frage();
            }
        } else {
            frage = new Frage();
        }

        frage.setFrage(frageText);
        frage.setAntworten(antworten);
        frage.setAngemeldeterBenutzer(
                (AngemeldeterBenutzer) session.getAttribute("AngemeldeterBenutzer"));

        frageService.saveFrage(frage, session);

        if (fragenkatalogId != null && fragenkatalogId > 0) {
            Fragenkatalog katalog = fragenkatalogService.getFragenkatalogById(fragenkatalogId);
            if (katalog != null) {
                katalog.getFragen().add(frage);
                fragenkatalogService.saveFragenkatalog(katalog, session);
                return "redirect:/fragenkatalog_ansicht?id=" + katalog.getId();
            }
        }

        return "redirect:/meine_fragen";
    }
}

