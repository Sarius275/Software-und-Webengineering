package quizzer.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Frage {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;
    private String frage;
    private String antwort1;
    private String antwort2;
    private String antwort3;
    private String antwort4;
    private String erstellungsdatum;

    @PrePersist
    public void setErstellungsdatum() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        this.erstellungsdatum = LocalDateTime.now().format(formatter);
    }
}
