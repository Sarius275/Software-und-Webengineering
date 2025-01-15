//Simon
package quizzer.model;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class AngemeldeterBenutzer extends Benutzer {

    private String email;
    private String password;

    @OneToMany(mappedBy = "angemeldeterBenutzer", fetch = FetchType.EAGER)
    private List<Frage> fragen = new ArrayList<>();

    @OneToMany(mappedBy = "angemeldeterBenutzer", fetch = FetchType.EAGER)
    private List<Fragenkatalog> fragenkataloge = new ArrayList<>();

    public AngemeldeterBenutzer(String benutzername, String email, String password) {
        super(benutzername);
        this.email = email;
        this.password = password;
    }
}
