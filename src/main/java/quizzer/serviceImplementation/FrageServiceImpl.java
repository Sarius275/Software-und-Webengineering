package quizzer.serviceImplementation;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import quizzer.model.AngemeldeterBenutzer;
import quizzer.model.Frage;
import quizzer.model.Fragenkatalog;
import quizzer.repository.AngemeldeterBenutzerRepository;
import quizzer.repository.FrageRepository;
import quizzer.service.FrageService;

import java.util.List;

@Service
public class FrageServiceImpl implements FrageService {

    @Autowired
    private FrageRepository frageRepository;
    @Autowired
    private AngemeldeterBenutzerRepository angemeldeterBenutzerRepository;

    @Override
    public void saveFrage(Frage frage, HttpSession session) {
        AngemeldeterBenutzer benutzer = (AngemeldeterBenutzer) session.getAttribute("AngemeldeterBenutzer");
        benutzer.getFragen().add(frage);
        angemeldeterBenutzerRepository.save(benutzer);
        frageRepository.save(frage);
    }

    @Override
    public Frage getFrageById(long id) {
        return frageRepository.findById(id).orElse(null);
    }

    @Override
    public List<Frage> getAlleFragen() {
        return (List<Frage>) frageRepository.findAll();
    }

    @Override
    public void loescheFrage(Long id) {
        Frage frage = frageRepository.findById(id).orElse(null);
        if (frage != null) {
            for (Fragenkatalog katalog : frage.getFragenkatalog()) {
                katalog.getFragen().remove(frage); // Von der anderen Seite entfernen
            }
            frageRepository.delete(frage);
        }
    }
}