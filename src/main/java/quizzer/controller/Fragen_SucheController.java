//Simon, Erik , Omar
package quizzer.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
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
    public String frageZuKatalogAuswaehlen(@RequestParam("fragenkatalogId") Long katalogId,
                                           Model model, HttpSession session) {
        List<Frage> alleFragen = frageService.getAlleFragen(session);

        model.addAttribute("alleFragen", alleFragen);
        model.addAttribute("katalogId", katalogId);

        return "Fragen_Suche";
    }

    @PostMapping("/frage_hinzufuegen")
    public String addFrageToFragenkatalog(@RequestParam("fragenkatalogId") Long katalogId,
                                          @RequestParam("frageIds") List<Long> frageIds,
                                          HttpSession session) {
        for (Long frageId : frageIds) {
            fragenkatalogService.addFrageToFragenkatalog(katalogId, frageId);
        }
        fragenkatalogService.saveFragenkatalog(fragenkatalogService.getFragenkatalogById(katalogId), session);

        return "redirect:/fragenkatalog_ansicht?id=" + katalogId;
    }
}
