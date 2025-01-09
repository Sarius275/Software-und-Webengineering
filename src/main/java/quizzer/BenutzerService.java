package quizzer;

import org.springframework.beans.factory.annotation.Autowired;

public interface BenutzerService {
    BenutzerRepository repo;

    @Autowired
    public Benutzer(BenutzerRepository repo) {
        repo.save(repo);
    }
}
