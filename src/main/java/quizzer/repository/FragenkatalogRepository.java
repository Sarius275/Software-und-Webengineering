package quizzer.repository;

import org.springframework.data.repository.CrudRepository;
import quizzer.model.Fragenkatalog;

public interface FragenkatalogRepository extends CrudRepository<Fragenkatalog, Long> {
    Fragenkatalog findByName(String name);
}
