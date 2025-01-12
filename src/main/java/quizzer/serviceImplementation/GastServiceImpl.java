package quizzer.serviceImplementation;

import org.springframework.stereotype.Service;
import quizzer.model.Gast;
import quizzer.service.GastService;

import java.util.List;

@Service
public class GastServiceImpl implements GastService {

    @Override
    public Gast saveGast(Gast gast) {
        return null;
    }

    @Override
    public Gast getGastById(Long id) {
        return null;
    }

    @Override
    public List<Gast> getAllGaeste() {
        return List.of();
    }

    @Override
    public void deleteGast(Long id) {

    }
}
