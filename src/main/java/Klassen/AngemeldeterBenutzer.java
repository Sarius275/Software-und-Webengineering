package Klassen;

import Interfaces.FragenService;
import Interfaces.FragenkatalogService;

import java.util.List;

public class AngemeldeterBenutzer extends Benutzer {
    private String benutzerName;
    private String passwort;
    private String eMail;
    private FragenkatalogService fragenkatalogService;
    private List<Fragenkatalog> fragenkataloge;
    private FragenService fragenService;
    private List<Frage> fragen;
}
