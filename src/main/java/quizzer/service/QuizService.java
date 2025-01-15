//Simon und Erik
package quizzer.service;

import jakarta.servlet.http.HttpSession;
import quizzer.model.*;

import java.util.List;

public interface QuizService {

    Quiz saveQuiz(Quiz quiz);

    Quiz getQuizById(long id);

    // Diese Methode erstellt eine Statistik für ein abgeschlossenes Quiz und speichert sie.
    Statistik createStatistikForQuiz(long quizId, int punkte, int beantworteteFragen, int korrekteAntworten, Benutzer benutzer);

    void startQuiz(Fragenkatalog fragenkatalog);

    Fragenkatalog getFragenkatalogById(long katalogId);

    int getPlayer1Score(HttpSession session);

    int getPlayer2Score(HttpSession session);

    String getSpielmodus(HttpSession session);

    void initQuiz(String spielmodus, long katalogId, HttpSession session);

    Frage getCurrentQuestion(HttpSession session);

    boolean processAnswer(String answer, HttpSession session);

    String getCurrentPlayerText(HttpSession session);

}
