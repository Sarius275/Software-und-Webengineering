//Simon und Erik
package quizzer.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import quizzer.model.AngemeldeterBenutzer;
import quizzer.model.Fragenkatalog;
import quizzer.service.FragenkatalogService;

@Controller
public class Fragenkatalog_AnsichtController {
    @Autowired
    private FragenkatalogService fragenkatalogService;

    @GetMapping("/fragenkatalog_ansicht")
    public String fragenkatalogAnsicht(@RequestParam(value = "id", required = false) Long id, Model model, HttpSession httpSession) {
        AngemeldeterBenutzer benutzer = (AngemeldeterBenutzer) httpSession.getAttribute("AngemeldeterBenutzer");
        if (benutzer == null) {
            model.addAttribute("error", "Benutzer wurde nicht gefunden.");
            return "redirect:/?error=userNotFound";
        }
        Fragenkatalog fragenkatalog;
        if (id != null) {
            fragenkatalog = fragenkatalogService.getFragenkatalogById(id);
            if (fragenkatalog == null) {
                throw new RuntimeException("Fragenkatalog nicht gefunden");
            }
        } else {
            fragenkatalog = new Fragenkatalog();
            fragenkatalog.setAngemeldeterBenutzer(benutzer);
        }
        model.addAttribute("fragenkatalog", fragenkatalog);
        return "Fragenkatalog_Ansicht";
    }

    @GetMapping("/frage_hinzufuegen")
    public String addFrageToFragenkatalog(@RequestParam("katalogId") Long katalogId, @RequestParam("frageId") Long frageId, Model model, HttpSession httpSession) {
        AngemeldeterBenutzer benutzer = (AngemeldeterBenutzer) httpSession.getAttribute("AngemeldeterBenutzer");
        if (benutzer == null) {
            model.addAttribute("error", "Benutzer wurde nicht gefunden.");
            return "redirect:/?error=userNotFound";
        }
        Fragenkatalog fragenkatalog = fragenkatalogService.getFragenkatalogById(katalogId);
        if (fragenkatalog != null && fragenkatalog.getAngemeldeterBenutzer().equals(benutzer)) {
            fragenkatalogService.addFrageToFragenkatalog(katalogId, frageId);
        } else {
            model.addAttribute("error", "Sie haben keine Berechtigung, diesen Fragenkatalog zu bearbeiten.");
        }
        return "redirect:/fragenkatalog_ansicht?id=" + katalogId;
    }

    @GetMapping("/frage_entfernen")
    public String removeFrageFromFragenkatalog(@RequestParam("katalogId") Long katalogId, @RequestParam("frageId") Long frageId, Model model, HttpSession httpSession) {
        AngemeldeterBenutzer benutzer = (AngemeldeterBenutzer) httpSession.getAttribute("AngemeldeterBenutzer");
        if (benutzer == null) {
            model.addAttribute("error", "Benutzer wurde nicht gefunden.");
            return "redirect:/?error=userNotFound";
        }

        Fragenkatalog fragenkatalog = fragenkatalogService.getFragenkatalogById(katalogId);
        if (fragenkatalog != null && fragenkatalog.getAngemeldeterBenutzer().equals(benutzer)) {
            fragenkatalogService.removeFrageFromFragenkatalog(katalogId, frageId);
        } else {
            model.addAttribute("error", "Sie haben keine Berechtigung, diesen Fragenkatalog zu bearbeiten.");
        }

        return "redirect:/fragenkatalog_ansicht?id=" + katalogId;
    }

}