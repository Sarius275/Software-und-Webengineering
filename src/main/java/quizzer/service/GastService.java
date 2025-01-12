//Simon
package quizzer.service;

import quizzer.model.Gast;

import java.util.List;

public interface GastService {

    Gast saveGast(Gast gast);

    Gast getGastById(Long id);

    List<Gast> getAllGaeste();

    void deleteGast(Long id);
}
