//Simon
package quizzer.repository;

import quizzer.model.Frage;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FrageRepository extends CrudRepository<Frage, Long> {
    List<Frage> findAllByFrage(String frage);
}
