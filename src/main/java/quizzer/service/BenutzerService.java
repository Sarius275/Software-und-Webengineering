package quizzer.service;

import org.springframework.stereotype.Service;
import quizzer.model.Benutzer;

@Service
public interface BenutzerService {
    Benutzer erstellen(Benutzer benutzer);
    Benutzer findByBenutzername(String benutzername);
}
