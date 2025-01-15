package quizzer.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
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

    @ManyToOne
    private AngemeldeterBenutzer angemeldeterBenutzer;

    @Column(name = "erstellungsdatum", nullable = false, updatable = false)
    private LocalDateTime erstellungsdatum;

    @ManyToMany(cascade = {CascadeType.DETACH, CascadeType.MERGE, CascadeType.PERSIST, CascadeType.REFRESH}, mappedBy = "fragenkatalog")
    private List<Frage> fragen;

    @PrePersist
    public void setErstellungsdatum() {
        this.erstellungsdatum = LocalDateTime.now();
    }

    public void addFrage(Frage frage) {
        this.fragen.add(frage);
    }

    public void removeFrage(Frage frage) {
        this.fragen.remove(frage);
    }
}
