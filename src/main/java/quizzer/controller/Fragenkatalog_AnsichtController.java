package quizzer.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import quizzer.model.AngemeldeterBenutzer;
import quizzer.model.Fragenkatalog;
import quizzer.service.FrageService;
import quizzer.service.FragenkatalogService;


@Controller
public class Fragenkatalog_AnsichtController {

    @Autowired
    private FragenkatalogService fragenkatalogService;
    @Autowired
    private FrageService frageService;


    @GetMapping("/fragenkatalog_ansicht")
    public String fragenkatalogAnsicht(@RequestParam(value = "id", required = false) Long id,
                                       Model model,
                                       HttpSession httpSession) {
        AngemeldeterBenutzer benutzer =
                (AngemeldeterBenutzer) httpSession.getAttribute("AngemeldeterBenutzer");
        if (benutzer == null) {
            model.addAttribute("error", "Benutzer wurde nicht gefunden.");
            return "redirect:/?error=userNotFound";
        }

        Fragenkatalog fragenkatalog;
        if (id != null && id > 0) {
            fragenkatalog = fragenkatalogService.getFragenkatalogById(id);
        } else {
            // Neuer Katalog
            fragenkatalog = new Fragenkatalog();
            fragenkatalog.setAngemeldeterBenutzer(benutzer);
        }

        model.addAttribute("fragenkatalog", fragenkatalog);
        return "Fragenkatalog_Ansicht";
    }


    @PostMapping("/fragenkatalog_speichern")
    public String saveFragenkatalog(
            @RequestParam(value = "id", required = false) Long fragenkatalogId,
            @RequestParam("name") String katalogName,
            Model model,
            HttpSession session) {

        AngemeldeterBenutzer benutzer =
                (AngemeldeterBenutzer) session.getAttribute("AngemeldeterBenutzer");
        if (benutzer == null) {
            model.addAttribute("error", "Benutzer wurde nicht gefunden.");
            return "redirect:/?error=userNotFound";
        }

        Fragenkatalog fragenkatalog;
        if (fragenkatalogId != null && fragenkatalogId > 0) {
            fragenkatalog = fragenkatalogService.getFragenkatalogById(fragenkatalogId);
            fragenkatalog.setName(katalogName);
        } else {
            fragenkatalog = new Fragenkatalog();
            fragenkatalog.setName(katalogName);
            fragenkatalog.setAngemeldeterBenutzer(benutzer);
        }

        fragenkatalogService.saveFragenkatalog(fragenkatalog, session);

        return "redirect:/meine_fragenkataloge";
    }


    @GetMapping("/frage_hinzufuegen")
    public String addFrageToFragenkatalog(
            @RequestParam("fragenkatalogId") Long katalogId) {
        return "redirect:/frage_zu_katalog_auswaehlen?fragenkatalogId=" + katalogId;
    }


    @GetMapping("/frage_entfernen")
    public String removeFrageFromFragenkatalog(
            @RequestParam("fragenkatalogId") Long katalogId,
            @RequestParam("frageId") Long frageId,
            Model model,
            HttpSession httpSession) {

        AngemeldeterBenutzer benutzer =
                (AngemeldeterBenutzer) httpSession.getAttribute("AngemeldeterBenutzer");
        if (benutzer == null) {
            model.addAttribute("error", "Benutzer wurde nicht gefunden.");
            return "redirect:/?error=userNotFound";
        }

        Fragenkatalog fragenkatalog =
                fragenkatalogService.getFragenkatalogById(katalogId);
        if (!fragenkatalog.getAngemeldeterBenutzer().equals(benutzer)) {
            model.addAttribute("error",
                    "Der angemeldete Benutzer ist nicht Eigentümer dieses Fragenkatalogs.");
            return "redirect:/meine_fragenkataloge";
        }

        fragenkatalogService.removeFrageFromFragenkatalog(katalogId, frageId);
        fragenkatalogService.saveFragenkatalog(fragenkatalog, httpSession);

        return "redirect:/fragenkatalog_ansicht?id=" + katalogId;
    }
}
