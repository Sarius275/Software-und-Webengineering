package quizzer.service;

import quizzer.model.AngemeldeterBenutzer;

public interface AngemeldeterBenutzerService {
    AngemeldeterBenutzer anmelden(String username);
    AngemeldeterBenutzer erstellen(AngemeldeterBenutzer benutzer);
}
