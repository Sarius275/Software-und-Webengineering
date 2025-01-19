//Simon, Alder, Omar
package quizzer.service;

import jakarta.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import quizzer.model.*;
import quizzer.repository.QuizRepository;
import quizzer.repository.StatistikRepository;

import java.util.Collections;
import java.util.List;

@Service
public class QuizService {

    private static final Logger logger = LoggerFactory.getLogger(QuizService.class);

    @Autowired
    private QuizRepository quizRepository;

    @Autowired
    private StatistikRepository statistikRepository;

    @Autowired
    private FragenkatalogService fragenkatalogService;

    public Quiz saveQuiz(Quiz quiz) {
        return quizRepository.save(quiz);
    }

    public Quiz getQuizById(long id) {
        return quizRepository.findById(id).orElse(null);
    }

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

    public void initQuiz(String spielmodus, long katalogId, HttpSession session) {
        logger.info("Initialisiere Quiz mit Spielmodus: {} und Fragenkatalog-ID: {}", spielmodus, katalogId);

        Fragenkatalog katalog = fragenkatalogService.getFragenkatalogById(katalogId);
        if (katalog == null || katalog.getFragen() == null || katalog.getFragen().isEmpty()) {
            throw new IllegalArgumentException("Ungültiger oder leerer Fragenkatalog.");
        }

        List<Frage> fragen = katalog.getFragen();
        Collections.shuffle(fragen);

        Quiz quiz = new Quiz(katalog);
        quiz.setPunkte(0);
        quiz = quizRepository.save(quiz); // in DB speichern

        session.setAttribute("quizId", quiz.getId());
        session.setAttribute("fragen", fragen);
        session.setAttribute("currentQuestionIndex", 0);
        session.setAttribute("player1Score", 0);
        session.setAttribute("player2Score", 0);
        session.setAttribute("isPlayer1Turn", true);
        session.setAttribute("isMultiplayer", "Multiplayer".equals(spielmodus));
    }

    public Frage getCurrentQuestion(HttpSession session) {
        List<Frage> fragen = (List<Frage>) session.getAttribute("fragen");
        int currentQuestionIndex = (int) session.getAttribute("currentQuestionIndex");

        if (fragen == null || currentQuestionIndex >= fragen.size()) {
            throw new IllegalStateException("Keine weitere Frage verfügbar (Quiz zu Ende).");
        }

        return fragen.get(currentQuestionIndex);
    }


    public boolean processAnswer(String answer, HttpSession session) {
        List<Frage> fragen = (List<Frage>) session.getAttribute("fragen");
        int currentQuestionIndex = (int) session.getAttribute("currentQuestionIndex");
        boolean isPlayer1Turn = (boolean) session.getAttribute("isPlayer1Turn");
        boolean isMultiplayer = (boolean) session.getAttribute("isMultiplayer");

        Frage currentQuestion = fragen.get(currentQuestionIndex);
        boolean isCorrect = currentQuestion.getAntworten().size() > 0
                && currentQuestion.getAntworten().get(0).equals(answer);

        if (isPlayer1Turn) {
            int player1Score = (int) session.getAttribute("player1Score");
            if (isCorrect) {
                player1Score++;
            }
            session.setAttribute("player1Score", player1Score);
        } else {
            int player2Score = (int) session.getAttribute("player2Score");
            if (isCorrect) {
                player2Score++;
            }
            session.setAttribute("player2Score", player2Score);
        }

        if (isMultiplayer) {
            session.setAttribute("isPlayer1Turn", !isPlayer1Turn);
            if (!isPlayer1Turn) {
                currentQuestionIndex++;
                session.setAttribute("currentQuestionIndex", currentQuestionIndex);
            }
        } else {
            currentQuestionIndex++;
            session.setAttribute("currentQuestionIndex", currentQuestionIndex);
        }

        return currentQuestionIndex >= fragen.size();
    }

    public String getCurrentPlayerText(HttpSession session) {
        boolean isMultiplayer = (boolean) session.getAttribute("isMultiplayer");
        boolean isPlayer1Turn = (boolean) session.getAttribute("isPlayer1Turn");

        if (isMultiplayer) {
            return isPlayer1Turn ? "Spieler 1 ist dran" : "Spieler 2 ist dran";
        }
        return null;
    }

    public int getPlayer1Score(HttpSession session) {
        Integer player1Score = (Integer) session.getAttribute("player1Score");
        return player1Score != null ? player1Score : 0;
    }

    public int getPlayer2Score(HttpSession session) {
        Integer player2Score = (Integer) session.getAttribute("player2Score");
        return player2Score != null ? player2Score : 0;
    }

    public String getSpielmodus(HttpSession session) {
        Boolean isMultiplayer = (Boolean) session.getAttribute("isMultiplayer");
        return (isMultiplayer != null && isMultiplayer) ? "Multiplayer" : "Singleplayer";
    }
}
