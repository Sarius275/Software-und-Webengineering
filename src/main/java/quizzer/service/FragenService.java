package quizzer.service;

import org.springframework.stereotype.Service;
import quizzer.model.Frage;

@Service
public interface FragenService {
    Frage erstellen(Frage frage);
    Frage bearbeiten(Frage frage);
}
