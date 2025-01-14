//Simon
package quizzer.service;

import jakarta.servlet.http.HttpSession;
import quizzer.model.AngemeldeterBenutzer;

public interface AngemeldeterBenutzerService {
    void saveAngemeldeterBenutzer(AngemeldeterBenutzer benutzer);
    AngemeldeterBenutzer getAngemeldeterBenutzerById(Long id);
    AngemeldeterBenutzer getAngemeldeterBenutzerByBenutzername(String benutzername);
    void deleteAngemeldeterBenutzer(Long id);
    AngemeldeterBenutzer getLoggedInBenutzer();
    void login(AngemeldeterBenutzer benutzer, String password);
    boolean authenticate(AngemeldeterBenutzer benutzer, String password);
    void logout();
    boolean isLoggedIn(HttpSession session);
}
