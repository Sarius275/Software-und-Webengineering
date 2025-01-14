package quizzer.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import quizzer.serviceImplementation.FrageServiceImpl;

@Controller
public class MeineFragenController {

    private FrageServiceImpl frageService;

    @GetMapping("/meine_fragen")
    public String meineFragen() {
        // HTML aus dem Ordner templates
        return "Meine_Fragen";
    }

    @PostMapping("/meine_fragen/delete/{id}")
    public String deleteQuestion(@PathVariable Integer id, Model model) {
        // Lösche die Frage mit der angegebenen ID
        frageService.deleteFrage(id);

        // Aktualisiere die Liste der Fragen
        model.addAttribute("questions", frageService.getAllFragen());
        //noch nicht ganz sicher wie ich das filtern kann nach nur 'meine' Fragen

        // Lade die Seite neu, ohne die gelöschte Frage
        return "meine_fragen"; // Name der HTML-Seite mit der Liste der Fragen
    }
}
