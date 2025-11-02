package miniProjet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public class NombreOccurrence extends Analyseur {
	@Override
    public List<MotFrequence> analyser(List<String> contenu) {
        Map<String, Double> occurrenceMap = new HashMap<>();
      
        for (String mot : contenu) {
            Double occurrence = occurrenceMap.get(mot);
            if (occurrence == null) {
                occurrenceMap.put(mot,(double) 1); // Premier occurrence du mot
            } else {
                occurrenceMap.put(mot, occurrence + 1); // Incrémenter le nombre d'occurrences
            }
        }
        
        // Création de la liste de MotOccurrence à partir de la map d'occurrences
        List<MotFrequence> motEtOccurrence = new ArrayList<>();
        for (Map.Entry<String, Double> entry : occurrenceMap.entrySet()) {
            MotFrequence mo = new MotFrequence(entry.getKey(), entry.getValue());
            motEtOccurrence.add(mo);
        }
       
        return motEtOccurrence;
    }
}
