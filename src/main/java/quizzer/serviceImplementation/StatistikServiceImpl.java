package quizzer.serviceImplementation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import quizzer.model.Statistik;
import quizzer.repository.StatistikRepository;
import quizzer.service.StatistikService;

import java.util.List;

@Service
public class StatistikServiceImpl implements StatistikService {

    @Autowired
    private StatistikRepository statistikRepository;

    @Override
    public Statistik saveStatistik(Statistik statistik) {
        return statistikRepository.save(statistik);
    }

    @Override
    public List<Statistik> findAllStatistiken() {
        return statistikRepository.findAll();
    }

    @Override
    public List<Statistik> getStatistikenByBenutzerId(Long benutzerId) {
        return statistikRepository.findByBenutzerId(benutzerId);
    }
}
