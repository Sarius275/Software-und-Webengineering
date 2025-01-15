//Simon
package quizzer.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Quiz {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    private String name;

    @ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.PERSIST)
    private Fragenkatalog fragenkatalog;

    private int punkte;

    public Quiz(Fragenkatalog fragenkatalog) {
        this.fragenkatalog = fragenkatalog;
        this.name = fragenkatalog.getName();
    }

    public void updatePunkte(int punkte) {
        this.punkte += punkte;
    }

    public Statistik createStatistik(int beantworteteFragen, int korrekteAntworten) {
        Statistik statistik = new Statistik();
        statistik.setQuiz(this);
        statistik.setPunkte(this.punkte);
        statistik.setBeantworteteFragen(beantworteteFragen);
        statistik.setKorrekteAntworten(korrekteAntworten);
        return statistik;
    }
}
