package quizzer.serviceImplementation;

import org.springframework.stereotype.Service;
import quizzer.model.AngemeldeterBenutzer;
import quizzer.service.AngemeldeterBenutzerService;

import java.util.List;

@Service
public class AngemeldeterBenutzerServiceImpl implements AngemeldeterBenutzerService {

    @Override
    public AngemeldeterBenutzer saveAngemeldeterBenutzer(AngemeldeterBenutzer benutzer) {
        return null;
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
    public List<AngemeldeterBenutzer> getAllAngemeldeteBenutzer() {
        return List.of();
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
