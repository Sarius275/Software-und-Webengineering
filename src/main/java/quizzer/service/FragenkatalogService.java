package quizzer.service;

import org.springframework.stereotype.Service;
import quizzer.model.Fragenkatalog;

@Service
public interface FragenkatalogService {
    Fragenkatalog erstellen(Fragenkatalog katalog);
    Fragenkatalog bearbeiten(Fragenkatalog katalog);
}
