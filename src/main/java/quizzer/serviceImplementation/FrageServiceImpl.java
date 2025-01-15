package quizzer.serviceImplementation;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import quizzer.model.Frage;
import quizzer.model.Fragenkatalog;
import quizzer.service.FrageService;

import java.util.List;

@Service
public class FrageServiceImpl implements FrageService {
    @Transactional
    @Override
    public void saveFrage(Frage frage) {

    }

    @Override
    public Frage getFrageById(long id) {
        return null;
    }

    @Override
    public List<Frage> getAlleFragen() {
        return List.of();
    }

    @Transactional
    @Override
    public void loescheFrage(long id) {

    }


}
