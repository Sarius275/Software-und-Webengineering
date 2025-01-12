//Simon
package quizzer.service;

import quizzer.model.Fragenkatalog;
import quizzer.model.Quiz;
import quizzer.model.Statistik;

import java.util.List;

public interface QuizService {

    Quiz saveQuiz(Quiz quiz);

    Quiz getQuizById(int id);

    void updateQuizPunkte(int quizId, int punkte);

    Statistik createStatistikForQuiz(int quizId, int beantworteteFragen, int korrekteAntworten);

    void startQuiz(Fragenkatalog fragenkatalog);

    String getNextQuestion(long katalogId);

    List<String> getAnswersForQuestion(long katalogId);

    Fragenkatalog getFragenkatalogById(long katalogId);

    int getPlayer1Score();

    int getPlayer2Score();

    String getSpielmodus();
}
