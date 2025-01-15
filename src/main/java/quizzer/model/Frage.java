//Simon
package quizzer.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;

@Entity
@Getter
@Setter
public class Frage {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;
    private String frage;
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "frage_katalog_mapping", // Name der Zwischentabelle
            joinColumns = {@JoinColumn(name = "frage_id")}, // FK von Frage
            inverseJoinColumns = {@JoinColumn(name = "fragenkatalog_id")} // FK von Fragenkatalog
    )
    private List<Fragenkatalog> fragenkatalog;
    @ManyToOne(fetch = FetchType.EAGER)
    private AngemeldeterBenutzer angemeldeterBenutzer;
    @ElementCollection(fetch = FetchType.EAGER)
    private List<String> antworten;
    @Column(name = "erstellungsdatum", nullable = false, updatable = false)
    private LocalDateTime erstellungsdatum;

    public Frage() {
        this.fragenkatalog = new ArrayList<>(); // Initialisiert Liste.
        this.antworten = new ArrayList<>();    // Optional (falls notwendig).
    }

    @PrePersist
    public void setErstellungsdatum() {
        this.erstellungsdatum = LocalDateTime.now();
    }

    public void setAntworten(List<String> antworten) {
        if (antworten != null && antworten.size() >= 1) {
            this.antworten = antworten;
        }
    }
}