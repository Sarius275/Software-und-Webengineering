package quizzer.service;

import quizzer.model.Frage;

public interface FragenService {
    Frage erstellen(Frage frage);
    Frage bearbeiten(Frage frage);
}
