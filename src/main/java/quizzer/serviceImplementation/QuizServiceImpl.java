package quizzer.serviceImplementation;

import org.springframework.stereotype.Service;
import quizzer.model.Quiz;
import quizzer.model.Statistik;
import quizzer.service.QuizService;

@Service
public class QuizServiceImpl implements QuizService {
    @Override
    public Quiz saveQuiz(Quiz quiz) {
        return null;
    }

    @Override
    public Quiz getQuizById(int id) {
        return null;
    }

    @Override
    public void updateQuizPunkte(int quizId, int punkte) {

    }

    @Override
    public Statistik createStatistikForQuiz(int quizId, int beantworteteFragen, int korrekteAntworten) {
        return null;
    }
}
