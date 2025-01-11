//Simon
package quizzer.service;

import quizzer.model.Quiz;
import quizzer.model.Statistik;

public interface QuizService {

    Quiz saveQuiz(Quiz quiz);

    Quiz getQuizById(int id);

    void updateQuizPunkte(int quizId, int punkte);

    Statistik createStatistikForQuiz(int quizId, int beantworteteFragen, int korrekteAntworten);
}
