//Simon
package quizzer.service;

import jakarta.servlet.http.HttpSession;
import jakarta.transaction.Transactional;
import quizzer.model.Frage;
import quizzer.model.Fragenkatalog;

import java.util.List;

public interface FrageService {

    @Transactional
    void saveFrage(Frage frage, HttpSession session);

    Frage getFrageById(long id);

    List<Frage> getAlleFragen();

    @Transactional
    void loescheFrage(Long id);
}
