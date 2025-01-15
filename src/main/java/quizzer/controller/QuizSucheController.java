//Erik und Simon
package quizzer.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import quizzer.model.Fragenkatalog;
import quizzer.service.FragenkatalogService;
import quizzer.service.QuizService;

import java.util.List;
import java.util.stream.Collectors;

@Controller
public class QuizSucheController {

    @Autowired
    private FragenkatalogService fragenkatalogService;

    @Autowired
    private QuizService quizService;

    public QuizSucheController(FragenkatalogService fragenkatalogService, QuizService quizService) {
        this.fragenkatalogService = fragenkatalogService;
        this.quizService = quizService;
    }

    @GetMapping("/singleplayer")
    public String singleplayer(Model model) {
        model.addAttribute("spielmodus", "Singleplayer");
        return "redirect:/quiz_suche";
    }

    @GetMapping("/quiz_suche")
    public String quizSuchePage(@RequestParam(value = "search", required = false) String search, Model model) {
        List<Fragenkatalog> kataloge = fragenkatalogService.getAllFragenkataloge();
        if (search != null && !search.isEmpty()) {
            kataloge = kataloge.stream()
                    .filter(k -> k.getName().toLowerCase().contains(search.toLowerCase()))
                    .collect(Collectors.toList());
        }

        model.addAttribute("fragenkataloge", kataloge);
        return "Quiz_Suche";
    }

    @PostMapping("/quiz_starten")
    public String startQuiz(@RequestParam("fragenkatalogId") long katalogId, Model model) {
        Fragenkatalog fragenkatalog = fragenkatalogService.getFragenkatalogById(katalogId);

        if (fragenkatalog == null) {
            model.addAttribute("error", "Fragenkatalog wurde nicht gefunden.");
            return "redirect:/quiz_suche";
        }

        try {
            quizService.startQuiz(fragenkatalog);
        } catch (Exception e) {
            model.addAttribute("error", "Das Quiz konnte nicht gestartet werden: " + e.getMessage());
            return "redirect:/quiz_suche";
        }

        model.addAttribute("fragenkatalog", fragenkatalog);
        return "redirect:/quiz_spielen";
    }

}