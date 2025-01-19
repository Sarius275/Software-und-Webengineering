//Erik, Simon, Omar
package quizzer.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import quizzer.model.AngemeldeterBenutzer;
import quizzer.model.Fragenkatalog;
import quizzer.service.FragenkatalogService;
import quizzer.service.QuizService;

import jakarta.servlet.http.HttpSession;
import java.util.List;
import java.util.stream.Collectors;

@Controller
public class QuizSucheController {

    @Autowired
    private FragenkatalogService fragenkatalogService;

    @Autowired
    private QuizService quizService;

    private static final Logger logger = LoggerFactory.getLogger(QuizSucheController.class);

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
    public String quizSuchePage(@RequestParam(value = "search", required = false) String search,
                                Model model,
                                HttpSession session) {

        List<Fragenkatalog> kataloge = fragenkatalogService.getAllFragenkataloge(session);
        if (search != null && !search.isEmpty()) {
            kataloge = kataloge.stream()
                    .filter(k -> k.getName().toLowerCase().contains(search.toLowerCase()))
                    .collect(Collectors.toList());
        }

        model.addAttribute("fragenkataloge", kataloge);
        return "Quiz_Suche";
    }

    @PostMapping("/quiz_starten")
    public String startQuiz(@RequestParam("fragenkatalogId") long katalogId,
                            Model model,
                            HttpSession session) {
        logger.info("Quiz gestartet mit Fragenkatalog-ID: {}", katalogId);

        AngemeldeterBenutzer benutzer = (AngemeldeterBenutzer) session.getAttribute("AngemeldeterBenutzer");
        if (benutzer == null) {
            model.addAttribute("error", "Benutzer wurde nicht gefunden.");
            return "redirect:/?error=userNotFound";
        }

        // Lade den Fragenkatalog
        Fragenkatalog fragenkatalog = fragenkatalogService.getFragenkatalogById(katalogId);
        if (fragenkatalog == null) {
            model.addAttribute("error", "Fragenkatalog wurde nicht gefunden.");
            return "redirect:/quiz_suche";
        }

        try {
            quizService.initQuiz("Singleplayer", katalogId, session);
            return "redirect:/quiz_spielen";
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            return "redirect:/quiz_suche";
        }
    }
}

