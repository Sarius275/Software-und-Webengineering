//Simon
package quizzer.repository;

import quizzer.model.Quiz;
import quizzer.model.Statistik;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StatistikRepository extends CrudRepository<Statistik, Long> {
    List<Statistik> findByQuizId(long quizId);
    List<Statistik> findByBenutzerId(long benutzerId);
    List<Statistik> findByBenutzerIdAndQuizId(long benutzerId, long quizId);
    List<Statistik> findByPunkteGreaterThan(long punkte);
}
