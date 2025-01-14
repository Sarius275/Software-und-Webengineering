//Simon
package quizzer.service;

import quizzer.model.Frage;

import java.util.List;

public interface FrageService {

    Frage saveFrage(Frage frage);

    Frage getFrageById(long id);

    List<Frage> getAlleFragen();

    void loescheFrage(long id);
}
