package quizzer.service;

import quizzer.model.Fragenkatalog;

public interface FragenkatalogService {
    Fragenkatalog erstellen(Fragenkatalog katalog);
    Fragenkatalog bearbeiten(Fragenkatalog katalog);
}
