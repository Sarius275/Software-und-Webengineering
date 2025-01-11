package quizzer.service;

import org.springframework.stereotype.Service;
import quizzer.model.AngemeldeterBenutzer;

@Service
public interface AngemeldeterBenutzerService {
    AngemeldeterBenutzer anmelden(String username);
    AngemeldeterBenutzer erstellen(AngemeldeterBenutzer benutzer);
}
