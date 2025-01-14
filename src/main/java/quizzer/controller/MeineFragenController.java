package quizzer.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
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
    public String meineFragen(Model model) {
        // Alle Fragen aus der Datenbank abrufen
        List<Frage> fragen = frageService.getAlleFragen();
        model.addAttribute("fragen", fragen);
        return "Meine_Fragen";
    }

    @PostMapping("/frage_loeschen")
    public String frageLoeschen(long id) {
        // Frage löschen
        frageService.loescheFrage(id);
        return "redirect:/meine_fragen";
    }
}
