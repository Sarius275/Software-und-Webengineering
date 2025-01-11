//Simon
package quizzer.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import quizzer.model.Gast;

@Repository
public interface GastRepository extends CrudRepository<Gast, Long> {
    //Gast besitzt keine benutzerdefinierten Rechte
}
