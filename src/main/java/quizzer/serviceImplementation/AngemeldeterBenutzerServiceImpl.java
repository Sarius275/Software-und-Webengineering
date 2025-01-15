//Erik & Simon
package quizzer.serviceImplementation;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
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

    private static final String SESSION_USER_KEY = "AngemeldeterBenutzer";

    @Autowired
    private AngemeldeterBenutzerRepository angemeldeterBenutzerRepository;

    @Autowired
    HttpSession session;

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
    AngemeldeterBenutzer benutzer = angemeldeterBenutzerRepository.findByBenutzername(benutzername);
    if (benutzer == null) {
        throw new IllegalArgumentException("Benutzer mit Benutzername '" + benutzername + "' existiert nicht.");
    }
    return benutzer;
}

    @Override
    public List<AngemeldeterBenutzer> getAllAngemeldeteBenutzer() {
        Iterable<AngemeldeterBenutzer> iterable = (angemeldeterBenutzerRepository.findAll());
        return StreamSupport.stream(iterable.spliterator(), false)  // Konvertiert das Iterable zu einem Stream
                .collect(Collectors.toList());
    } //Für mögliche Erweiterung später

    @Override
    public void deleteAngemeldeterBenutzer(Long id) {
        angemeldeterBenutzerRepository.deleteById(id);
    }

    @Override
    public AngemeldeterBenutzer getLoggedInBenutzer() {
        Object sessionUser = session.getAttribute(SESSION_USER_KEY);
        if (sessionUser instanceof AngemeldeterBenutzer) {
            return (AngemeldeterBenutzer) sessionUser;
        }
        return null;
    }

    @Override
    public boolean login(AngemeldeterBenutzer benutzer, String password) {
        if (authenticate(benutzer, password)) {
            session.setAttribute(SESSION_USER_KEY, benutzer);
            return true;
        } else {
            return false;
        }
    }

    @Override
    public boolean authenticate(AngemeldeterBenutzer benutzer, String password) {
        return password.equals(benutzer.getPassword());
    }

    @Override
    public void logout() {
        session.removeAttribute(SESSION_USER_KEY);
    }

    @Override
    public boolean isLoggedIn() {
        return session.getAttribute(SESSION_USER_KEY) != null;
    }
}
