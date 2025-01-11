//Simon
package quizzer.service;

import quizzer.model.Statistik;

import java.util.List;

public interface StatistikService {

    Statistik saveStatistik(Statistik statistik);

    List<Statistik> getStatistikenByQuizId(int quizId);

    List<Statistik> getStatistikenByBenutzerId(int benutzerId);

    List<Statistik> getStatistikenByBenutzerIdAndQuizId(int benutzerId, int quizId);

    List<Statistik> getStatistikenWithPunkteGreaterThan(int punkte);
}
