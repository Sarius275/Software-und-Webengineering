package quizzer.serviceImplementation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import quizzer.model.Fragenkatalog;
import quizzer.model.Frage;
import quizzer.repository.FragenkatalogRepository;
import quizzer.repository.FrageRepository;
import quizzer.service.FragenkatalogService;

import java.util.List;
import java.util.Optional;

@Service
public class FragenkatalogServiceImpl implements FragenkatalogService {

    @Autowired
    private FragenkatalogRepository fragenkatalogRepository;

    @Autowired
    private FrageRepository frageRepository;

    @Override
    public Fragenkatalog saveFragenkatalog(Fragenkatalog fragenkatalog) {
        return fragenkatalogRepository.save(fragenkatalog);
    }

    @Override
    public Fragenkatalog getFragenkatalogById(Long id) {
        return fragenkatalogRepository.findById(id).orElse(null);
    }

    @Override
    public Fragenkatalog getFragenkatalogByName(String name) {
        return fragenkatalogRepository.findByName(name);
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
        Optional<Fragenkatalog> katalogOpt = fragenkatalogRepository.findById(fragenkatalogId);
        Optional<Frage> frageOpt = frageRepository.findById(frageId);

        if (katalogOpt.isPresent() && frageOpt.isPresent()) {
            Fragenkatalog katalog = katalogOpt.get();
            katalog.addFrage(frageOpt.get());
            fragenkatalogRepository.save(katalog);
        }
    }

    @Override
    public void removeFrageFromFragenkatalog(Long fragenkatalogId, Long frageId) {
        Optional<Fragenkatalog> katalogOpt = fragenkatalogRepository.findById(fragenkatalogId);
        Optional<Frage> frageOpt = frageRepository.findById(frageId);

        if (katalogOpt.isPresent() && frageOpt.isPresent()) {
            Fragenkatalog katalog = katalogOpt.get();
            katalog.removeFrage(frageOpt.get());
            fragenkatalogRepository.save(katalog);
        }
    }
}
