package quizzer.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Frage {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    private String frage;

    @ManyToMany(mappedBy = "fragenkatalog")
    private List<Fragenkatalog> fragenkatalog;

    @ManyToOne
    private AngemeldeterBenutzer angemeldeterBenutzer;

    @ElementCollection
    @Getter
    private List<String> antworten;

    @Column(name = "erstellungsdatum", nullable = false, updatable = false)
    private LocalDateTime erstellungsdatum;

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
