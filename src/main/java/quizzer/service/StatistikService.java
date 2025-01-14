//Simon
package quizzer.service;

import quizzer.model.Benutzer;
import quizzer.model.Quiz;
import quizzer.model.Statistik;

import java.util.List;

public interface StatistikService {

    Statistik saveStatistik(Statistik statistik);

    List<Statistik> getStatistikenByBenutzerId(long benutzerId);
}
