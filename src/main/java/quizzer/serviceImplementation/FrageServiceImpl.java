package quizzer.serviceImplementation;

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

    @Override
    public Frage saveFrage(Frage frage) {
        return frageRepository.save(frage);
    }

    @Override
    public Frage getFrageById(Integer id) {
        return frageRepository.findById(id).orElse(null);
    }

    @Override
    public Frage getFrageByFrage(String frageText) {
        return frageRepository.findByFrage(frageText);
    }

    @Override
    public List<Frage> getAllFragen() {
        return (List<Frage>) frageRepository.findAll();
    }

    @Override
    public void deleteFrage(Integer id) {
        frageRepository.deleteById(id);
    }
}

