//Simon
package quizzer.repository;

import quizzer.model.Frage;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FrageRepository extends CrudRepository<Frage, Integer> {
    Frage findByFrage(String frage);
}
