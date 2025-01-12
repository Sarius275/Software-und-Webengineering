package quizzer.serviceImplementation;

import org.springframework.stereotype.Service;
import quizzer.model.Fragenkatalog;
import quizzer.service.FragenkatalogService;

import java.util.List;

@Service
public class FragenkatalogServiceImpl implements FragenkatalogService {
    @Override
    public Fragenkatalog saveFragenkatalog(Fragenkatalog fragenkatalog) {
        return null;
    }

    @Override
    public Fragenkatalog getFragenkatalogById(Long id) {
        return null;
    }

    @Override
    public Fragenkatalog getFragenkatalogByName(String name) {
        return null;
    }

    @Override
    public List<Fragenkatalog> getAllFragenkataloge() {
        return List.of();
    }

    @Override
    public void deleteFragenkatalog(Long id) {

    }

    @Override
    public void addFrageToFragenkatalog(Long fragenkatalogId, Long frageId) {

    }

    @Override
    public void removeFrageFromFragenkatalog(Long fragenkatalogId, Long frageId) {

    }
}
