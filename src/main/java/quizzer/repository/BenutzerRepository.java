package quizzer.repository;

import org.springframework.data.repository.CrudRepository;
import quizzer.model.Benutzer;

public interface BenutzerRepository extends CrudRepository<Benutzer, Long> {
    Benutzer findByBenutzername(String benutzername);
}
