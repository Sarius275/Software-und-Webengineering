package quizzer.serviceImplementation;

import org.springframework.stereotype.Service;
import quizzer.model.Benutzer;
import quizzer.service.BenutzerService;

import java.util.List;

@Service
public class BenutzerServiceImpl implements BenutzerService {
    @Override
    public Benutzer saveBenutzer(Benutzer benutzer) {
        return null;
    }

    @Override
    public Benutzer getBenutzerById(Long id) {
        return null;
    }

    @Override
    public Benutzer getBenutzerByBenutzername(String benutzername) {
        return null;
    }

    @Override
    public List<Benutzer> getAllBenutzer() {
        return List.of();
    }

    @Override
    public void deleteBenutzer(Long id) {

    }

    @Override
    public boolean existsBenutzerByBenutzername(String benutzername) {
        return false;
    }
}
