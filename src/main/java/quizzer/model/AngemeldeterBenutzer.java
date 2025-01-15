//Simon
package quizzer.model;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class AngemeldeterBenutzer extends Benutzer {

    private String email;
    private String password;

    @OneToMany(mappedBy = "angemeldeterBenutzer")
    private List<Frage> frage;

    @OneToMany(mappedBy = "angemeldeterBenutzer")
    private List<Fragenkatalog> fragenkatalog;

    public AngemeldeterBenutzer(String benutzername, String email, String password) {
        super(benutzername);
        this.email = email;
        this.password = password;
    }
}
