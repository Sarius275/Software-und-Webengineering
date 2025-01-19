//Erik, Simon, Omar
package quizzer.service;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import quizzer.model.AngemeldeterBenutzer;
import quizzer.repository.AngemeldeterBenutzerRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
public class AngemeldeterBenutzerService {

    private static final String SESSION_USER_KEY = "AngemeldeterBenutzer";

    @Autowired
    private AngemeldeterBenutzerRepository angemeldeterBenutzerRepository;

    @Autowired
    private HttpSession session;

    public void saveAngemeldeterBenutzer(AngemeldeterBenutzer benutzer) {
        angemeldeterBenutzerRepository.save(benutzer);
    }

    public AngemeldeterBenutzer getAngemeldeterBenutzerById(Long id) {
        Optional<AngemeldeterBenutzer> ergebnis = angemeldeterBenutzerRepository.findById(id);
        return ergebnis.orElse(null);
    }

    public AngemeldeterBenutzer getAngemeldeterBenutzerByBenutzername(String benutzername) {
        return angemeldeterBenutzerRepository.findByBenutzername(benutzername);
    }

    public List<AngemeldeterBenutzer> getAllAngemeldeteBenutzer() {
        return StreamSupport.stream(angemeldeterBenutzerRepository.findAll().spliterator(), false)
                .collect(Collectors.toList());
    }

    public void deleteAngemeldeterBenutzer(Long id) {
        angemeldeterBenutzerRepository.deleteById(id);
    }

    public AngemeldeterBenutzer getLoggedInBenutzer() {
        return (AngemeldeterBenutzer) session.getAttribute(SESSION_USER_KEY);
    }

    public boolean login(AngemeldeterBenutzer benutzer, String password) {
        if (authenticate(benutzer, password)) {
            session.setAttribute(SESSION_USER_KEY, benutzer);
            return true;
        } else {
            return false;
        }
    }

    public boolean authenticate(AngemeldeterBenutzer benutzer, String password) {
        return password.equals(benutzer.getPassword());
    }

    public void logout() {
        session.removeAttribute(SESSION_USER_KEY);
    }

    public boolean isLoggedIn() {
        return session.getAttribute(SESSION_USER_KEY) != null;
    }
}
