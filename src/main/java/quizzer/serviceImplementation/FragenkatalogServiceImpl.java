package quizzer.serviceImplementation;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import quizzer.model.AngemeldeterBenutzer;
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
    public void saveFragenkatalog(Fragenkatalog fragenkatalog, HttpSession session) {
        if (fragenkatalog.getAngemeldeterBenutzer() != null) {
            fragenkatalogRepository.save(fragenkatalog);
        } else {
            fragenkatalog.setAngemeldeterBenutzer((AngemeldeterBenutzer) session.getAttribute("AngemeldeterBenutzer"));
        }
    }

    @Override
    public Fragenkatalog getFragenkatalogById(Long id) {
        return fragenkatalogRepository.findById(id).orElse(null);
    }

    @Override
    public List<Fragenkatalog> getAllFragenkataloge() {
        return (List<Fragenkatalog>) fragenkatalogRepository.findAll();
    }

    @Override
    public void deleteFragenkatalog(Long id) {
        Fragenkatalog katalog = getFragenkatalogById(id);

        if (katalog != null) {
            katalog.getFragen().forEach(frage -> frage.getFragenkatalog().remove(katalog));
            katalog.getFragen().clear(); // Beziehungen entfernen

            fragenkatalogRepository.delete(katalog); // Jetzt löschen
        } else {
            throw new IllegalArgumentException("Fragenkatalog konnte nicht gefunden werden.");
        }
    }

    @Override
    public void addFrageToFragenkatalog(Long frageId, Long katalogId) {
        Frage frage = frageRepository.findById(frageId).orElse(null);
        Fragenkatalog katalog = fragenkatalogRepository.findById(katalogId).orElse(null);

        if (frage != null && katalog != null) {
            if (!frage.getFragenkatalog().contains(katalog)) {
                frage.getFragenkatalog().add(katalog); // Frage hinzufügen
                katalog.getFragen().add(frage);       // Fragenkatalog aktualisieren
            }
        }

        frageRepository.save(frage); // Beide speichern
        fragenkatalogRepository.save(katalog);
    }

    @Override
    public void removeFrageFromFragenkatalog(Long fragenkatalogId, Long frageId) {
        Fragenkatalog fragenkatalog = getFragenkatalogById(fragenkatalogId);
        Frage frage = frageRepository.findById(frageId).orElse(null);

        if (fragenkatalog != null && frage != null) {
            if (fragenkatalog.getFragen().contains(frage)) {
                fragenkatalog.getFragen().remove(frage); // Verknüpfung entfernen
                frage.getFragenkatalog().remove(fragenkatalog); // Möglichkeit: auch Rückrichtung entfernen

                fragenkatalogRepository.save(fragenkatalog); // Änderungen speichern
                frageRepository.save(frage);
            }
        } else {
            // Optional: Fehlerbehandlung
            throw new IllegalArgumentException("Frage oder Katalog konnte nicht gefunden werden.");
        }
    }
}