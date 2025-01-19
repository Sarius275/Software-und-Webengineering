// Erik
package quizzer.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import quizzer.model.Statistik;
import quizzer.repository.StatistikRepository;

import java.util.List;

@Service
public class StatistikService {

    @Autowired
    private StatistikRepository statistikRepository;

    public Statistik saveStatistik(Statistik statistik) {return statistikRepository.save(statistik);
    }

    public List<Statistik> getStatistikenByBenutzerId(long benutzerId) {
        return statistikRepository.findByBenutzerId(benutzerId);
    }
}
