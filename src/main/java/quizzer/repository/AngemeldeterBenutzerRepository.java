package quizzer.repository;

import org.springframework.data.repository.CrudRepository;
import quizzer.model.AngemeldeterBenutzer;

public interface AngemeldeterBenutzerRepository extends CrudRepository<AngemeldeterBenutzer, Long> {
    AngemeldeterBenutzer findByBenutzername(String benutzername);
}
