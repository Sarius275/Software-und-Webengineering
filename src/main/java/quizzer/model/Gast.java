//Simon
package quizzer.model;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Gast extends Benutzer {

    public Gast(String benutzername) {
        super(benutzername);
    }
}
