//Simon
package quizzer.service;

import quizzer.model.Benutzer;
import quizzer.model.Quiz;
import quizzer.model.Statistik;

import java.util.List;

public interface StatistikService {

    Statistik saveStatistik(Statistik statistik);

    List<Statistik> getStatistikenByQuizId(int quizId);

    List<Statistik> getStatistikenByBenutzer(Benutzer benutzer);

    List<Statistik> getStatistikenByBenutzerAndQuiz(Benutzer benutzer, Quiz quiz);

    List<Statistik> getStatistikenWithPunkteGreaterThan(int punkte);

    List<Statistik> getStatistikenByBenutzerId(long benutzerId);
}
