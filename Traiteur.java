package miniProjet;

import java.util.List;

abstract public class Traiteur {
    public Traiteur() {
        // Constructeur par défaut
    }
    
    // Méthode pour traiter le contenu
   abstract  public List<String> traiter(List<String> contenu) ;
    
}
