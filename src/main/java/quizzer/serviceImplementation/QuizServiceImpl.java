package quizzer.serviceImplementation;

import quizzer.model.Fragenkatalog;
import quizzer.model.Quiz;
import quizzer.model.Statistik;
import quizzer.model.Benutzer;
import quizzer.repository.StatistikRepository;
import quizzer.repository.QuizRepository;
import quizzer.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
    public void updateQuizPunkte(long quizId, int punkte) {
        Quiz quiz = getQuizById(quizId);
        if (quiz != null) {
            quiz.setPunkte(punkte);
            quizRepository.save(quiz);
        }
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
        // Implementierung der Logik, um das Quiz zu starten
    }

    @Override
    public String getNextQuestion(long katalogId) {
        // Implementierung der Logik, um die nächste Frage zu holen
        return null;
    }

    @Override
    public List<String> getAnswersForQuestion(long katalogId) {
        // Implementierung der Logik, um die Antworten für eine Frage zu holen
        return null;
    }

    @Override
    public Fragenkatalog getFragenkatalogById(long katalogId) {
        // Implementierung der Logik, um den Fragenkatalog zu holen
        return null;
    }

    @Override
    public int getPlayer1Score() {
        // Implementierung der Logik, um den Punktestand von Spieler 1 zu holen
        return 0;
    }

    @Override
    public int getPlayer2Score() {
        // Implementierung der Logik, um den Punktestand von Spieler 2 zu holen
        return 0;
    }

    @Override
    public String getSpielmodus() {
        // Implementierung der Logik, um den Spielmodus zu holen
        return null;
    }
}
