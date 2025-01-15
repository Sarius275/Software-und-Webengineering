package quizzer.serviceImplementation;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import quizzer.model.Frage;
import quizzer.repository.FrageRepository;
import quizzer.service.FrageService;

import java.util.List;

@Service
public class FrageServiceImpl implements FrageService {

    @Autowired
    private FrageRepository frageRepository;

    @Transactional
    @Override
    public void saveFrage(Frage frage) {
        frageRepository.save(frage);
    }

    @Override
    public Frage getFrageById(long id) {
        return frageRepository.findById(id).orElse(null);
    }

    @Override
    public List<Frage> getAlleFragen() {
        return (List<Frage>) frageRepository.findAll();
    }

    @Transactional
    @Override
    public void loescheFrage(long id) {
        frageRepository.deleteById(id);
    }
}