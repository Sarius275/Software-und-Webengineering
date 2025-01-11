package quizzer.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Fragenkatalog {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;
    private String name;
    private int erstellerId;
    private String erstellungsdatum;
    @OneToMany(cascade = CascadeType.ALL)
    private List<Frage> fragen;

    @PrePersist
    public void setErstellungsdatumBeforeSave() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        this.erstellungsdatum = LocalDateTime.now().format(formatter);
    }
}
