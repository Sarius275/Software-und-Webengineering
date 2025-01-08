package quizzer;

import org.springframework.web.bind.annotation.GetMapping;

public class StatistikController {

    @GetMapping("/statistik")
    public String statistik() {
        return "Statistik";
    }
}
