//Simon
package quizzer.service;

import quizzer.model.AngemeldeterBenutzer;

import java.util.List;

public interface AngemeldeterBenutzerService {
    void saveAngemeldeterBenutzer(AngemeldeterBenutzer benutzer);
    AngemeldeterBenutzer getAngemeldeterBenutzerById(Long id);
    AngemeldeterBenutzer getAngemeldeterBenutzerByBenutzername(String benutzername);
    void deleteAngemeldeterBenutzer(Long id);
    AngemeldeterBenutzer getLoggedInBenutzer();
    boolean login(AngemeldeterBenutzer benutzer, String password);
    boolean authenticate(AngemeldeterBenutzer benutzer, String password);
    void logout();
    boolean isLoggedIn();
    public List<AngemeldeterBenutzer> getAllAngemeldeteBenutzer();
}
