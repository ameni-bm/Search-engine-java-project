package miniProjet;
import java.util.List;

public abstract class Analyseur {
    
    public Analyseur() {
    }
    abstract public List<MotFrequence> analyser( List<String> contenu);
}
