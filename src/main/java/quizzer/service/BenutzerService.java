package quizzer.service;

import quizzer.model.Benutzer;

public interface BenutzerService {
    Benutzer erstellen(Benutzer benutzer);
    Benutzer findByBenutzername(String benutzername);
}
