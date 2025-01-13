package quizzer.serviceImplementation;

import org.springframework.stereotype.Service;
import quizzer.model.Frage;
import quizzer.service.FrageService;

import java.util.List;

@Service
public class FrageServiceImpl implements FrageService {
    @Override
    public Frage saveFrage(Frage frage) {
        return null;
    }

    @Override
    public Frage getFrageById(Integer id) {
        return null;
    }

    @Override
    public Frage getFrageByFrage(String frage) {
        return null;
    }

    @Override
    public List<Frage> getAllFragen() {
        return List.of();
    }

    @Override
    public void deleteFrage(Integer id) {

    }
}
