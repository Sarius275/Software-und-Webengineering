package quizzer.controller;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MultiplayerController {
    @GetMapping("/multiplayer")
    public String showMultiplayer() {
        return "Multiplayer";
    }

    @PostMapping("/multiplayer")
    public String submitMultiplayer(@RequestParam("player2_name") String name) {

        return "redirect:/quiz_suche";
    }
}
