package quizzer.serviceImplementation;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Service;
import quizzer.model.AngemeldeterBenutzer;
import quizzer.repository.AngemeldeterBenutzerRepository;
import quizzer.service.AngemeldeterBenutzerService;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
public class AngemeldeterBenutzerServiceImpl implements AngemeldeterBenutzerService {

    private AngemeldeterBenutzerRepository angemeldeterBenutzerRepository;

    @Override
    public void saveAngemeldeterBenutzer(AngemeldeterBenutzer benutzer) {
        angemeldeterBenutzerRepository.save(benutzer);
    }

    @Override
    public AngemeldeterBenutzer getAngemeldeterBenutzerById(Long id) {
        Optional<AngemeldeterBenutzer> ergebnis = angemeldeterBenutzerRepository.findById(id);
        if(ergebnis.isPresent()) {
            return ergebnis.get();
        }
        else {
            return null;
            //Könnte Probleme machen wenn nicht null sicher der Controller
        }
    }

    @Override
    public AngemeldeterBenutzer getAngemeldeterBenutzerByBenutzername(String benutzername) {
        return angemeldeterBenutzerRepository.findByBenutzername(benutzername);
    }

    @Override
    public List<AngemeldeterBenutzer> getAllAngemeldeteBenutzer() {
        Iterable<AngemeldeterBenutzer> iterable = (angemeldeterBenutzerRepository.findAll());
        return StreamSupport.stream(iterable.spliterator(), false)  // Konvertiert das Iterable zu einem Stream
                .collect(Collectors.toList());
    }

    @Override
    public void deleteAngemeldeterBenutzer(Long id) {
        angemeldeterBenutzerRepository.deleteById(id);
    }

    @Override
    public AngemeldeterBenutzer getLoggedInBenutzer() {
        return null;
    }

    @Override
    public void login(AngemeldeterBenutzer benutzer, String password) {
        ;
    }

    @Override
    public void logout() {

    }

    @Override
    public boolean isLoggedIn(HttpSession session) {
        return session.getAttribute("loggedInBenutzer") != null;
    }
}
