package quizzer.serviceImplementation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import quizzer.model.AngemeldeterBenutzer;
import quizzer.repository.AngemeldeterBenutzerRepository;
import quizzer.service.AngemeldeterBenutzerService;

import java.util.List;

@Service
public class AngemeldeterBenutzerServiceImpl implements AngemeldeterBenutzerService {

    @Autowired
    private AngemeldeterBenutzerRepository angemeldeterBenutzerrepo;

    @Override
    public void saveAngemeldeterBenutzer(AngemeldeterBenutzer benutzer) {
        angemeldeterBenutzerrepo.save(benutzer);
    }

    @Override
    public AngemeldeterBenutzer getAngemeldeterBenutzerById(Long id) {
        return null;
    }

    @Override
    public AngemeldeterBenutzer getAngemeldeterBenutzerByBenutzername(String benutzername) {
        return null;
    }

    @Override
    public void deleteAngemeldeterBenutzer(Long id) {

    }

    @Override
    public AngemeldeterBenutzer getLoggedInBenutzer() {
        return null;
    }

    @Override
    public boolean login(AngemeldeterBenutzer benutzer, String password) {
        return true;
    }

    @Override
    public void logout() {

    }

    @Override
    public boolean isLoggedIn() {
        return false;
    }
}
