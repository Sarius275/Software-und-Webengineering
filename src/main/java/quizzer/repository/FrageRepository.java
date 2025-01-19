//Simon, Omar
package quizzer.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import quizzer.model.Frage;

import java.util.List;

@Repository
public interface FrageRepository extends CrudRepository<Frage, Long> {
    List<Frage> findByAngemeldeterBenutzerId(Long benutzerId);
}
