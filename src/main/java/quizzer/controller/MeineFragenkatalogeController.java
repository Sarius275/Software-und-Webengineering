// Simon & Erik
package quizzer.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import quizzer.model.AngemeldeterBenutzer;
import quizzer.model.Fragenkatalog;
import quizzer.service.FragenkatalogService;

import java.util.List;

@Controller
public class MeineFragenkatalogeController {

    private final FragenkatalogService fragenkatalogService;

    public MeineFragenkatalogeController(FragenkatalogService fragenkatalogService) {
        this.fragenkatalogService = fragenkatalogService;
    }

    @GetMapping("/meine_fragenkataloge")
    public String meineFragenkataloge(Model model, HttpSession httpSession) {
        AngemeldeterBenutzer benutzer =
                (AngemeldeterBenutzer) httpSession.getAttribute("AngemeldeterBenutzer");

        if (benutzer == null) {
            model.addAttribute("error", "Benutzer wurde nicht gefunden.");
            return "redirect:/?error=userNotFound";
        }

        List<Fragenkatalog> fragenkataloge = fragenkatalogService.getAllFragenkataloge(httpSession);
        model.addAttribute("fragenkataloge", fragenkataloge);

        return "Meine_Fragenkataloge";
    }

    @PostMapping("/meine_fragenkataloge/delete/{id}")
    public String loeschmeineFragenkataloge(@PathVariable long id) {
        fragenkatalogService.deleteFragenkatalog(id);
        return "redirect:/meine_fragenkataloge";
    }
}
