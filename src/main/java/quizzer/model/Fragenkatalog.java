//Simon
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
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "fragenkatalog_fragen", joinColumns = @JoinColumn(name = "fragenkatalog_id"), inverseJoinColumns = @JoinColumn(name = "frage_id"))
    private List<Frage> fragen;
    @ManyToOne(fetch = FetchType.EAGER)
    private AngemeldeterBenutzer angemeldeterBenutzer;
    @Column(name = "erstellungsdatum", nullable = false, updatable = false)
    private LocalDateTime erstellungsdatum;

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