//Simon
package quizzer.service;

import quizzer.model.AngemeldeterBenutzer;

import java.util.List;

public interface AngemeldeterBenutzerService {
    AngemeldeterBenutzer saveAngemeldeterBenutzer(AngemeldeterBenutzer benutzer);
    AngemeldeterBenutzer getAngemeldeterBenutzerById(Long id);
    AngemeldeterBenutzer getAngemeldeterBenutzerByBenutzername(String benutzername);
    List<AngemeldeterBenutzer> getAllAngemeldeteBenutzer();
    void deleteAngemeldeterBenutzer(Long id);
    AngemeldeterBenutzer getLoggedInBenutzer();
    boolean login(AngemeldeterBenutzer benutzer, String password);
    void logout();
    boolean isLoggedIn();
}
