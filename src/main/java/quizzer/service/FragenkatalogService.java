//Simon
package quizzer.service;

import jakarta.servlet.http.HttpSession;
import quizzer.model.Fragenkatalog;

import java.util.List;

public interface FragenkatalogService {

    void saveFragenkatalog(Fragenkatalog fragenkatalog, HttpSession session);

    Fragenkatalog getFragenkatalogById(Long id);

    List<Fragenkatalog> getAllFragenkataloge();

    void deleteFragenkatalog(Long id);

    void addFrageToFragenkatalog(Long fragenkatalogId, Long frageId);

    void removeFrageFromFragenkatalog(Long fragenkatalogId, Long frageId);
}
