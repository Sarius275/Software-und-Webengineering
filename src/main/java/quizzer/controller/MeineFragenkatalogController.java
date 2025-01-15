// Simon
package quizzer.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import quizzer.service.FragenkatalogService;
import quizzer.model.Fragenkatalog;

import java.util.List;

@Controller
public class MeineFragenkatalogController {

    private final FragenkatalogService fragenkatalogService;

    public MeineFragenkatalogController(FragenkatalogService fragenkatalogService) {
        this.fragenkatalogService = fragenkatalogService;
    }

    @GetMapping("/meine_fragenkataloge")
    public String meineFragenkataloge(@RequestParam(value = "benutzerId", required = false) Long benutzerId, Model model) {

        if (benutzerId == null) {
            model.addAttribute("error", "Ungültige Benutzer-ID");
            return "redirect:/?error=missingId";
        }

        List<Fragenkatalog> fragenkataloge = fragenkatalogService.getAllFragenkataloge();
        model.addAttribute("fragenkataloge", fragenkataloge);
        return "Meine_Fragenkataloge";
    }
}
