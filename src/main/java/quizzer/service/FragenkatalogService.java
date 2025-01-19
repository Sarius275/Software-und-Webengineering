//Omar, Alder, Simon
package quizzer.service;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import quizzer.model.AngemeldeterBenutzer;
import quizzer.model.Frage;
import quizzer.model.Fragenkatalog;
import quizzer.repository.AngemeldeterBenutzerRepository;
import quizzer.repository.FrageRepository;
import quizzer.repository.FragenkatalogRepository;

import java.util.Collections;
import java.util.List;

@Service
public class FragenkatalogService {

    @Autowired
    private FragenkatalogRepository fragenkatalogRepository;
    @Autowired
    private AngemeldeterBenutzerRepository benutzerRepository;
    @Autowired
    private FrageRepository frageRepository;

    public void saveFragenkatalog(Fragenkatalog fragenkatalog, HttpSession session) {
        AngemeldeterBenutzer benutzer =
                (AngemeldeterBenutzer) session.getAttribute("AngemeldeterBenutzer");
        if (benutzer != null) {
            fragenkatalog.setAngemeldeterBenutzer(benutzer);

            if (!benutzer.getFragenkataloge().contains(fragenkatalog)) {
                benutzer.getFragenkataloge().add(fragenkatalog);
            }
            benutzerRepository.save(benutzer);
        }
        fragenkatalogRepository.save(fragenkatalog);
    }

    public Fragenkatalog getFragenkatalogById(long katalogId) {
        return fragenkatalogRepository.findById(katalogId).orElseThrow(() ->
                new IllegalArgumentException("Fragenkatalog mit ID " + katalogId + " nicht gefunden."));
    }

    public List<Fragenkatalog> getAllFragenkataloge(HttpSession session) {
        AngemeldeterBenutzer benutzer =
                (AngemeldeterBenutzer) session.getAttribute("AngemeldeterBenutzer");
        if (benutzer != null) {
            return fragenkatalogRepository.findByAngemeldeterBenutzerId(benutzer.getId());
        }
        return Collections.emptyList();
    }

    public void deleteFragenkatalog(Long id) {
        Fragenkatalog katalog = getFragenkatalogById(id);
        if (katalog != null) {
            if (katalog.getFragen() != null) {
                for (Frage frage : katalog.getFragen()) {
                    frage.getFragenkatalog().remove(katalog);
                    frageRepository.save(frage);
                }
                katalog.getFragen().clear();
            }
            AngemeldeterBenutzer benutzer = katalog.getAngemeldeterBenutzer();
            if (benutzer != null) {
                benutzer.getFragenkataloge().remove(katalog);
                benutzerRepository.save(benutzer);
            }
            fragenkatalogRepository.delete(katalog);
        }
    }


    public void addFrageToFragenkatalog(Long katalogId, Long frageId) {
        Fragenkatalog katalog = fragenkatalogRepository.findById(katalogId).orElse(null);
        Frage frage = frageRepository.findById(frageId).orElse(null);

        if (katalog != null && frage != null) {
            if (!katalog.getFragen().contains(frage)) {
                katalog.getFragen().add(frage);
            }
            if (!frage.getFragenkatalog().contains(katalog)) {
                frage.getFragenkatalog().add(katalog);
            }
            fragenkatalogRepository.save(katalog);
            frageRepository.save(frage);
        } else {
            throw new IllegalArgumentException("Frage oder Katalog existiert nicht.");
        }
    }


    public void removeFrageFromFragenkatalog(Long katalogId, Long frageId) {
        Fragenkatalog katalog = getFragenkatalogById(katalogId);
        Frage frage = frageRepository.findById(frageId).orElse(null);

        if (katalog != null && frage != null) {
            katalog.getFragen().remove(frage);
            frage.getFragenkatalog().remove(katalog);

            fragenkatalogRepository.save(katalog);
            frageRepository.save(frage);
        } else {
            throw new IllegalArgumentException("Frage oder Katalog konnte nicht gefunden werden.");
        }
    }
}

