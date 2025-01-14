//Simon
package quizzer.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import quizzer.model.Fragenkatalog;
import quizzer.model.Frage;
import quizzer.model.Statistik;
import quizzer.model.Benutzer;
import quizzer.service.QuizService;
import quizzer.service.BenutzerService;

import java.util.Collections;
import java.util.List;

@Controller
public class QuizSpielenController {

    @Autowired
    private QuizService quizService;

    @Autowired
    private BenutzerService benutzerService;

    public QuizSpielenController(QuizService quizService, BenutzerService benutzerService) {
        this.quizService = quizService;
        this.benutzerService = benutzerService;
    }

    private int currentQuestionIndex = 0;
    private int player1Score = 0;
    private int player2Score = 0;
    private boolean isMultiplayer = false;
    private boolean isPlayer1Turn = true;

    private List<Frage> fragen;

    @PostMapping("/quiz_spielen")
    public String startQuiz(
            @RequestParam("spielmodus") String spielmodus,
            @RequestParam("katalogId") long katalogId,
            @RequestParam("benutzerId") Long benutzerId,  // Benutzer-ID als Parameter
            Model model) {

        // Fragenkatalog abrufen
        Fragenkatalog katalog = quizService.getFragenkatalogById(katalogId);
        if (katalog == null) {
            model.addAttribute("error", "Fragenkatalog nicht gefunden.");
            return "redirect:/quiz_suche";
        }

        // Benutzer abrufen
        Benutzer benutzer = benutzerService.getBenutzerById(benutzerId);  // Benutzer-Service für Benutzer abrufen
        if (benutzer == null) {
            model.addAttribute("error", "Benutzer nicht gefunden.");
            return "redirect:/login";
        }

        // Fragen mischen und vorbereiten
        fragen = katalog.getFragen();
        Collections.shuffle(fragen);

        currentQuestionIndex = 0;
        player1Score = 0;
        player2Score = 0;
        isMultiplayer = "Multiplayer".equals(spielmodus);
        isPlayer1Turn = true;

        model.addAttribute("question", fragen.get(currentQuestionIndex).getFrage());
        model.addAttribute("answers", fragen.get(currentQuestionIndex).getAntworten());
        model.addAttribute("player", isMultiplayer ? "Spieler 1 ist dran" : null);
        model.addAttribute("spielmodus", spielmodus);
        model.addAttribute("benutzer", benutzer);  // Benutzer ins Model einfügen

        return "Quiz_spielen";
    }

    @PostMapping("/quiz_beantworten")
    public String processAnswer(
            @RequestParam("answer") String answer,
            @RequestParam("benutzerId") long benutzerId,  // Benutzer-ID weiterreichen
            @RequestParam("QuizId") int quizId,
            Model model) {

        Frage currentQuestion = fragen.get(currentQuestionIndex);
        boolean isCorrect = currentQuestion.getAntworten().get(0).equals(answer);  // Antwort prüfen

        // Multiplayer-Logik
        if (isMultiplayer) {
            if (isPlayer1Turn) {
                if (isCorrect) player1Score++;  // Spieler 1 Punkt hinzufügen
                isPlayer1Turn = false;
                model.addAttribute("player", "Spieler 2 ist dran");
            } else {
                if (isCorrect) player2Score++;  // Spieler 2 Punkt hinzufügen
                isPlayer1Turn = true;
                currentQuestionIndex++;  // Zur nächsten Frage wechseln
            }
        } else {
            if (isCorrect) player1Score++;  // Einzelspieler-Punkt hinzufügen
            currentQuestionIndex++;
        }

        // Wenn alle Fragen beantwortet sind, Statistik speichern und zum Ergebnis weiterleiten
        if (currentQuestionIndex >= fragen.size()) {
            // Statistik für das Quiz speichern
            Statistik statistik = quizService.createStatistikForQuiz(
                    quizId, player1Score + player2Score, currentQuestionIndex, player1Score + player2Score, benutzerService.getBenutzerById(benutzerId));

            model.addAttribute("player1Score", player1Score);
            model.addAttribute("player2Score", isMultiplayer ? player2Score : null);
            model.addAttribute("statistik", statistik);  // Statistik ins Model einfügen

            return "redirect:/quiz_spielende";
        }

        // Frage und Antworten für die nächste Runde setzen
        model.addAttribute("question", fragen.get(currentQuestionIndex).getFrage());
        model.addAttribute("answers", fragen.get(currentQuestionIndex).getAntworten());
        model.addAttribute("player", isMultiplayer && isPlayer1Turn ? "Spieler 1 ist dran" : "Spieler 2 ist dran");

        return "Quiz_spielen";
    }
}
