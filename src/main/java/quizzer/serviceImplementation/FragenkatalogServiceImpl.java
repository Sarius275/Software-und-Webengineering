package quizzer.serviceImplementation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import quizzer.model.Frage;
import quizzer.model.Fragenkatalog;
import quizzer.repository.FrageRepository;
import quizzer.repository.FragenkatalogRepository;
import quizzer.service.FragenkatalogService;

import java.util.List;

@Service
public class FragenkatalogServiceImpl implements FragenkatalogService {
    @Autowired
    private FragenkatalogRepository fragenkatalogRepository;
    @Autowired
    private FrageRepository frageRepository;

    @Override
    public void saveFragenkatalog(Fragenkatalog fragenkatalog) {
        fragenkatalogRepository.save(fragenkatalog);
    }

    @Override
    public Fragenkatalog getFragenkatalogById(Long id) {
        return fragenkatalogRepository.findById(id).orElse(null);
    }

    @Override
    public Fragenkatalog getFragenkatalogByName(String name) {
        return fragenkatalogRepository.findAllByName(name).stream().findFirst().orElse(null);
    }

    @Override
    public List<Fragenkatalog> getAllFragenkataloge() {
        return (List<Fragenkatalog>) fragenkatalogRepository.findAll();
    }

    @Override
    public void deleteFragenkatalog(Long id) {
        fragenkatalogRepository.deleteById(id);
    }

    @Override
    public void addFrageToFragenkatalog(Long fragenkatalogId, Long frageId) {
        Fragenkatalog fragenkatalog = getFragenkatalogById(fragenkatalogId);
        Frage frage = frageRepository.findById(frageId).orElse(null);
        if (fragenkatalog != null && frage != null) {
            fragenkatalog.addFrage(frage);
            saveFragenkatalog(fragenkatalog);
        }
    }

    @Override
    public void removeFrageFromFragenkatalog(Long fragenkatalogId, Long frageId) {
        Fragenkatalog fragenkatalog = getFragenkatalogById(fragenkatalogId);
        Frage frage = frageRepository.findById(frageId).orElse(null);
        if (fragenkatalog != null && frage != null) {
            fragenkatalog.removeFrage(frage);
            saveFragenkatalog(fragenkatalog);
        }
    }
}