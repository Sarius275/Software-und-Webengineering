//Simon
package quizzer.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Fragenkatalog {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    private String name;

    private int erstellerId;

    @Column(name = "erstellungsdatum", nullable = false, updatable = false)
    private LocalDateTime erstellungsdatum;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "fragenkatalog_id")
    private List<Frage> fragen = new ArrayList<>();

    /**
     * Setze das aktuelle Datum und die Uhrzeit als Erstellungsdatum
     */
    @PrePersist
    public void setErstellungsdatum() {
        this.erstellungsdatum = LocalDateTime.now();
    }

    /**
     * Methode zum Hinzufügen von Fragen
     * @param frage
     */
    public void addFrage(Frage frage) {
        this.fragen.add(frage);
    }

    /**
     * Methode zum Entfernen von Fragen
     * @param frage
     */
    public void removeFrage(Frage frage) {
        this.fragen.remove(frage);
    }
}
