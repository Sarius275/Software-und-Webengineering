//Simon
package quizzer.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import quizzer.model.AngemeldeterBenutzer;
import quizzer.model.Benutzer;
import quizzer.model.Gast;
import quizzer.service.AngemeldeterBenutzerService;

@Controller
public class MultiplayerController {

    @Autowired
    private AngemeldeterBenutzerService angBenutzerService;

    public MultiplayerController(AngemeldeterBenutzerService angBenutzerService) {
        this.angBenutzerService = angBenutzerService;
    }

    @GetMapping("/multiplayer")
    public String getPlayer2NamePage() {
        return "Multiplayer";
    }

    @PostMapping("/multiplayer")
    public String startMultiplayer(@RequestParam("player2_name") String player2_name, Model model, HttpSession httpSession) {


        Benutzer player1 = (AngemeldeterBenutzer) httpSession.getAttribute("AngemeldeterBenutzer");
        Gast player2 = new Gast(player2_name);

        if (player1 == null) {
            player1 = new Gast("Gast");
        }

        model.addAttribute("player1_name", player1.getBenutzername());
        model.addAttribute("player2_name", player2.getBenutzername());
        model.addAttribute("spielmodus", "Multiplayer");

        return "redirect:/quiz_suche";
    }
}
