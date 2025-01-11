//Simon
package quizzer.service;

import quizzer.model.Frage;

import java.util.List;

public interface FrageService {

    Frage saveFrage(Frage frage);

    Frage getFrageById(Integer id);

    Frage getFrageByFrage(String frage);

    List<Frage> getAllFragen();

    void deleteFrage(Integer id);
}
