//Simon
package quizzer.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import quizzer.model.Benutzer;

@Repository
public interface BenutzerRepository extends CrudRepository<Benutzer, Long> {
    Benutzer findByBenutzername(String benutzername);
}
