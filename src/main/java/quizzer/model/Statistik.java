//Simon
package quizzer.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Statistik {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    @ManyToOne(fetch = FetchType.EAGER)
    private Quiz quiz; // Verknüpfung mit einem bestimmten Quiz

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "benutzer_id") // Verknüpfung mit der Benutzer-Entity
    private Benutzer benutzer;

    private int punkte; // Die im Quiz erzielten Punkte

    private int beantworteteFragen;

    private int korrekteAntworten;

    private LocalDateTime spielzeit; // Zeit, wann das Spiel gespielt wurde

    @PrePersist
    public void setSpielzeit() {
        this.spielzeit = LocalDateTime.now();
    }
}
