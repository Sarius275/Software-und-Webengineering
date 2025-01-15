package quizzer.serviceImplementation;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import quizzer.model.*;
import quizzer.repository.StatistikRepository;
import quizzer.repository.QuizRepository;
import quizzer.service.QuizService;

import java.util.Collections;
import java.util.List;

@Service
public class QuizServiceImpl implements QuizService {

    @Autowired
    private QuizRepository quizRepository;

    @Autowired
    private StatistikRepository statistikRepository;

    @Override
    public Quiz saveQuiz(Quiz quiz) {
        return quizRepository.save(quiz);
    }

    @Override
    public Quiz getQuizById(long id) {
        return quizRepository.findById(id).orElse(null);
    }

    @Override
    public Statistik createStatistikForQuiz(long quizId, int punkte, int beantworteteFragen, int korrekteAntworten, Benutzer benutzer) {
        Quiz quiz = getQuizById(quizId);
        if (quiz != null) {
            Statistik statistik = new Statistik();
            statistik.setQuiz(quiz);
            statistik.setPunkte(punkte);
            statistik.setBeantworteteFragen(beantworteteFragen);
            statistik.setKorrekteAntworten(korrekteAntworten);
            statistik.setBenutzer(benutzer);
            return statistikRepository.save(statistik);
        }
        return null;
    }

    @Override
    public void startQuiz(Fragenkatalog fragenkatalog) {
        // 1. Überprüfen, ob der Fragenkatalog gültig ist
        if (fragenkatalog == null || fragenkatalog.getFragen() == null || fragenkatalog.getFragen().isEmpty()) {
            throw new IllegalArgumentException("Der Fragenkatalog ist ungültig oder enthält keine Fragen.");
        }

        // 2. Eine neue Quiz-Instanz erstellen
        Quiz quiz = new Quiz(fragenkatalog);
        quiz.setFragenkatalog(fragenkatalog);
        quiz.setPunkte(0);

        // 4. Quiz in die Datenbank speichern
        quizRepository.save(quiz);
    }

    @Override
    public void initQuiz(String spielmodus, long katalogId, HttpSession session) {
        Fragenkatalog katalog = getFragenkatalogById(katalogId);
        if (katalog == null || katalog.getFragen() == null || katalog.getFragen().isEmpty()) {
            throw new IllegalArgumentException("Ungültiger oder leerer Fragenkatalog.");
        }

        List<Frage> fragen = katalog.getFragen();
        Collections.shuffle(fragen);

        session.setAttribute("fragen", fragen);
        session.setAttribute("currentQuestionIndex", 0);
        session.setAttribute("player1Score", 0);
        session.setAttribute("player2Score", 0);
        session.setAttribute("isPlayer1Turn", true);
        session.setAttribute("isMultiplayer", "Multiplayer".equals(spielmodus));
    }

    @Override
    public Frage getCurrentQuestion(HttpSession session) {
        List<Frage> fragen = (List<Frage>) session.getAttribute("fragen");
        int currentQuestionIndex = (int) session.getAttribute("currentQuestionIndex");

        if (fragen == null || currentQuestionIndex >= fragen.size()) {
            throw new IllegalStateException("Keine weitere Frage verfügbar.");
        }

        return fragen.get(currentQuestionIndex);
    }

    @Override
    public boolean processAnswer(String answer, HttpSession session) {
        List<Frage> fragen = (List<Frage>) session.getAttribute("fragen");
        int currentQuestionIndex = (int) session.getAttribute("currentQuestionIndex");
        boolean isPlayer1Turn = (boolean) session.getAttribute("isPlayer1Turn");
        boolean isMultiplayer = (boolean) session.getAttribute("isMultiplayer");

        Frage currentQuestion = fragen.get(currentQuestionIndex);
        boolean isCorrect = currentQuestion.getAntworten().get(0).equals(answer); // Annahme: Erste Antwort ist korrekt

        // Punkte aktualisieren
        if (isPlayer1Turn) {
            int player1Score = (int) session.getAttribute("player1Score");
            if (isCorrect) player1Score++;
            session.setAttribute("player1Score", player1Score);
        } else {
            int player2Score = (int) session.getAttribute("player2Score");
            if (isCorrect) player2Score++;
            session.setAttribute("player2Score", player2Score);
        }

        // Spieler wechseln
        if (isMultiplayer) {
            session.setAttribute("isPlayer1Turn", !isPlayer1Turn);
        }

        // Frageindex erhöhen für Einzelspielermodus oder nächste Frage
        if (!isMultiplayer || !isPlayer1Turn) {
            currentQuestionIndex++;
            session.setAttribute("currentQuestionIndex", currentQuestionIndex);
        }

        // Überprüfe, ob das Quiz beendet ist
        return currentQuestionIndex >= fragen.size();
    }

    @Override
    public String getCurrentPlayerText(HttpSession session) {
        boolean isMultiplayer = (boolean) session.getAttribute("isMultiplayer");
        boolean isPlayer1Turn = (boolean) session.getAttribute("isPlayer1Turn");

        if (isMultiplayer) {
            return isPlayer1Turn ? "Spieler 1 ist dran" : "Spieler 2 ist dran";
        }
        return null;
    }

    @Override
    public Fragenkatalog getFragenkatalogById(long katalogId) {
        // Simuliert das Abrufen eines Fragenkatalogs aus einer Datenquelle/Repositiory
        return quizRepository.findById(katalogId)
                .map(Quiz::getFragenkatalog)
                .orElseThrow(() -> new IllegalArgumentException("Fragenkatalog mit ID " + katalogId + " nicht gefunden."));
    }

    @Override
    public int getPlayer1Score(HttpSession session) {
        // Punktestand von Spieler 1 aus der Session abrufen
        Integer player1Score = (Integer) session.getAttribute("player1Score");
        return player1Score != null ? player1Score : 0;
    }

    @Override
    public int getPlayer2Score(HttpSession session) {
        // Punktestand von Spieler 2 aus der Session abrufen
        Integer player2Score = (Integer) session.getAttribute("player2Score");
        return player2Score != null ? player2Score : 0;
    }

    @Override
    public String getSpielmodus(HttpSession session) {
        // Spielmodus (Singleplayer oder Multiplayer) aus der Session abrufen
        Boolean isMultiplayer = (Boolean) session.getAttribute("isMultiplayer");
        return (isMultiplayer != null && isMultiplayer) ? "Multiplayer" : "Singleplayer";
    }
}