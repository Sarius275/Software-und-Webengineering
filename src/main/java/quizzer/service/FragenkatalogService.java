//Simon
package quizzer.service;

import quizzer.model.Fragenkatalog;

import java.util.ArrayList;
import java.util.List;

public interface FragenkatalogService {

    Fragenkatalog saveFragenkatalog(Fragenkatalog fragenkatalog);

    Fragenkatalog getFragenkatalogById(Long id);

    Fragenkatalog getFragenkatalogByName(String name);

    List<Fragenkatalog> getAllFragenkataloge();

    void deleteFragenkatalog(Long id);

    void addFrageToFragenkatalog(Long fragenkatalogId, Long frageId);

    void removeFrageFromFragenkatalog(Long fragenkatalogId, Long frageId);
}
