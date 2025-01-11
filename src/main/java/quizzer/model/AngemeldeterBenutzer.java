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
public class AngemeldeterBenutzer extends Benutzer {

    private String email;
    private String password;

    public AngemeldeterBenutzer(String benutzername, String email, String password) {
        super(benutzername);
        this.email = email;
        this.password = password;
    }
}
