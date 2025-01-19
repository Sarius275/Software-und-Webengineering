//Simon, Omar
package quizzer.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import quizzer.model.AngemeldeterBenutzer;

@Repository
public interface AngemeldeterBenutzerRepository extends CrudRepository<AngemeldeterBenutzer, Long> {
    AngemeldeterBenutzer findByBenutzername(String benutzername);
}
