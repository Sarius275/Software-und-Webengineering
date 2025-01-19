//Simon, Omar
package quizzer.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import quizzer.model.AngemeldeterBenutzer;
import quizzer.model.Frage;
import quizzer.service.FrageService;

import java.util.List;

@Controller
public class MeineFragenController {

    @Autowired
    private FrageService frageService;

    public MeineFragenController(FrageService frageService) {
        this.frageService = frageService;
    }

    @GetMapping("/meine_fragen")
    public String meineFragen(Model model, HttpSession httpSession) {
        AngemeldeterBenutzer benutzer = (AngemeldeterBenutzer) httpSession.getAttribute("AngemeldeterBenutzer");

        if (benutzer == null) {
            model.addAttribute("error", "Benutzer wurde nicht gefunden.");
            return "redirect:/?error=userNotFound";
        }

        List<Frage> fragen = frageService.getAlleFragen(httpSession);
        model.addAttribute("fragen", fragen);

        return "Meine_Fragen";
    }

    @PostMapping("/meine_fragen/delete/{id}")
    public String frageLoeschen(@PathVariable long id) {
        // Frage löschen
        frageService.loescheFrage(id);
        return "redirect:/meine_fragen";
    }
}

