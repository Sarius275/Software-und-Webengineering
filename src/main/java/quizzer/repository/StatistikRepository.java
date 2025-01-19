//Simon
package quizzer.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import quizzer.model.Statistik;

import java.util.List;

@Repository
public interface StatistikRepository extends CrudRepository<Statistik, Long> {
    List<Statistik> findByBenutzerId(long benutzerId);
}
