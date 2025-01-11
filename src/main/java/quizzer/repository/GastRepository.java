package quizzer.repository;

import org.springframework.data.repository.CrudRepository;
import quizzer.model.Gast;

public interface GastRepository extends CrudRepository<Gast, Long> {
    //Gast besitzt keine benutzerdefinierten Rechte
}
