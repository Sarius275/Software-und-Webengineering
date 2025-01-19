//Simon
package quizzer.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
public class Frage {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    private String frage;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "frage_katalog_mapping",
            joinColumns = {@JoinColumn(name = "frage_id")},
            inverseJoinColumns = {@JoinColumn(name = "fragenkatalog_id")})
    private List<Fragenkatalog> fragenkatalog = new ArrayList<>();

    @ManyToOne(fetch = FetchType.EAGER)
    private AngemeldeterBenutzer angemeldeterBenutzer;

    @ElementCollection(fetch = FetchType.EAGER)
    private List<String> antworten = new ArrayList<>();

    @Column(name = "erstellungsdatum", nullable = false, updatable = false)
    private LocalDateTime erstellungsdatum;

    @PrePersist
    public void setErstellungsdatum() {
        this.erstellungsdatum = LocalDateTime.now();
    }
}
