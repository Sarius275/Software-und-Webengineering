//Simon
package quizzer.service;

import quizzer.model.Benutzer;

import java.util.List;

public interface BenutzerService {

    Benutzer saveBenutzer(Benutzer benutzer);

    Benutzer getBenutzerById(Long id);

    Benutzer getBenutzerByBenutzername(String benutzername);

    List<Benutzer> getAllBenutzer();

    void deleteBenutzer(Long id);

    boolean existsBenutzerByBenutzername(String benutzername);
}
