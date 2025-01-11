//Simon
package quizzer.repository;

import quizzer.model.Quiz;
import quizzer.model.Statistik;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StatistikRepository extends CrudRepository<Statistik, Integer> {
    List<Statistik> findByQuizId(int quizId);
    List<Statistik> findByBenutzerId(int benutzerId);
    List<Statistik> findByBenutzerIdAndQuizId(int benutzerId, int quizId);
    List<Quiz> findByPunkteGreaterThan(int punkte);
}
