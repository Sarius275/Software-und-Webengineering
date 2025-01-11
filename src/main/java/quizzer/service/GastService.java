package quizzer.service;

import org.springframework.stereotype.Service;
import quizzer.model.Quiz;

@Service
public interface GastService {
    void Quizstarten(Quiz quiz);
    void Quizbeenden(Quiz quiz);
}
