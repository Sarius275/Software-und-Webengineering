//Simon
package quizzer.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import quizzer.model.Fragenkatalog;
import java.util.List; //alder
@Repository
public interface FragenkatalogRepository extends CrudRepository<Fragenkatalog, Long> {
    Fragenkatalog findByName(String name);
}
