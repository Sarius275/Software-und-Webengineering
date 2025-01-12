//Simon
package quizzer.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import quizzer.model.Quiz;

@Repository
public interface QuizRepository extends CrudRepository<Quiz, Integer> {

}
