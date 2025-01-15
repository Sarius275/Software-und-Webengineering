// Simon & Erik
package quizzer.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import quizzer.model.AngemeldeterBenutzer;
import quizzer.model.Fragenkatalog;
import quizzer.service.FragenkatalogService;

@Controller
public class Fragenkatalog_AnsichtController {

    private final FragenkatalogService fragenkatalogService;

    public Fragenkatalog_AnsichtController(FragenkatalogService fragenkatalogService) {
        this.fragenkatalogService = fragenkatalogService;
    }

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
        }

        model.addAttribute("fragenkatalog", fragenkatalog);
        return "Fragenkatalog_Ansicht";
    }
}
