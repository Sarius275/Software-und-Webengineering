//Simon, Omar
package quizzer.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import quizzer.model.Fragenkatalog;
import java.util.List;

@Repository
public interface FragenkatalogRepository extends CrudRepository<Fragenkatalog, Long> {
    List<Fragenkatalog> findByAngemeldeterBenutzerId(Long benutzerId);
}
