//Omar , Alder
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
public class FrageService {

    @Autowired
    private FrageRepository frageRepository;
    @Autowired
    private AngemeldeterBenutzerRepository benutzerRepository;
    @Autowired
    private FragenkatalogRepository katalogRepository;


    public void saveFrage(Frage frage, HttpSession session) {
        AngemeldeterBenutzer benutzer =
                (AngemeldeterBenutzer) session.getAttribute("AngemeldeterBenutzer");

        if (benutzer != null) {
            frage.setAngemeldeterBenutzer(benutzer);
            if (!benutzer.getFragen().contains(frage)) {
                benutzer.getFragen().add(frage);
            }
            benutzerRepository.save(benutzer);
        }

        frageRepository.save(frage);
    }

    public Frage getFrageById(long id) {
        return frageRepository.findById(id).orElse(null);
    }

    public List<Frage> getAlleFragen(HttpSession session) {
        AngemeldeterBenutzer benutzer =
                (AngemeldeterBenutzer) session.getAttribute("AngemeldeterBenutzer");
        if (benutzer != null) {
            return frageRepository.findByAngemeldeterBenutzerId(benutzer.getId());
        }
        return Collections.emptyList();
    }


    public void loescheFrage(Long id) {
        Frage frage = frageRepository.findById(id).orElse(null);
        if (frage != null) {
            for (Fragenkatalog katalog : frage.getFragenkatalog()) {
                katalog.getFragen().remove(frage);
                katalogRepository.save(katalog);
            }

            AngemeldeterBenutzer benutzer = frage.getAngemeldeterBenutzer();
            if (benutzer != null) {
                benutzer.getFragen().remove(frage);
                benutzerRepository.save(benutzer);
            }

            frageRepository.delete(frage);
        }
    }
}


