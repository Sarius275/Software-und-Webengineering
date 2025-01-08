package quizzer;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class StatistikController {

    @GetMapping("/statistik")
    public String showstatistik() {
        return "Statistik";
    }
}
