//Simon und Erik
package quizzer.service;

import quizzer.model.Fragenkatalog;
import quizzer.model.Quiz;
import quizzer.model.Statistik;
import quizzer.model.Benutzer;

import java.util.List;

public interface QuizService {

    Quiz saveQuiz(Quiz quiz);

    Quiz getQuizById(long id);

    void updateQuizPunkte(long quizId, int punkte);

    // Diese Methode erstellt eine Statistik für ein abgeschlossenes Quiz und speichert sie.
    Statistik createStatistikForQuiz(long quizId, int punkte, int beantworteteFragen, int korrekteAntworten, Benutzer benutzer);

    void startQuiz(Fragenkatalog fragenkatalog);

    String getNextQuestion(long katalogId);

    List<String> getAnswersForQuestion(long katalogId);

    Fragenkatalog getFragenkatalogById(long katalogId);

    int getPlayer1Score();

    int getPlayer2Score();

    String getSpielmodus();
}
