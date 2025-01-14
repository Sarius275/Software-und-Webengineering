//Simon
package quizzer.service;

import quizzer.model.AngemeldeterBenutzer;

public interface AngemeldeterBenutzerService {
    void saveAngemeldeterBenutzer(AngemeldeterBenutzer benutzer);
    AngemeldeterBenutzer getAngemeldeterBenutzerById(Long id);
    AngemeldeterBenutzer getAngemeldeterBenutzerByBenutzername(String benutzername);
    void deleteAngemeldeterBenutzer(Long id);
    AngemeldeterBenutzer getLoggedInBenutzer();
    boolean login(AngemeldeterBenutzer benutzer, String password);
    void logout();
    boolean isLoggedIn();
}
