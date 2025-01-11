package quizzer.serviceImplementation;

import org.springframework.stereotype.Service;
import quizzer.model.Statistik;
import quizzer.service.StatistikService;

import java.util.List;

@Service
public class StatistikServiceImpl implements StatistikService {
    @Override
    public Statistik saveStatistik(Statistik statistik) {
        return null;
    }

    @Override
    public List<Statistik> getStatistikenByQuizId(int quizId) {
        return List.of();
    }

    @Override
    public List<Statistik> getStatistikenByBenutzerId(int benutzerId) {
        return List.of();
    }

    @Override
    public List<Statistik> getStatistikenByBenutzerIdAndQuizId(int benutzerId, int quizId) {
        return List.of();
    }

    @Override
    public List<Statistik> getStatistikenWithPunkteGreaterThan(int punkte) {
        return List.of();
    }
}
