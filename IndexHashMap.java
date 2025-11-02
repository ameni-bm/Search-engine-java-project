package miniProjet;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class IndexHashMap implements Index {
    private Map<String, List<MotOccurrence>> index;

    public IndexHashMap() {
        this.index = new HashMap<>();
    }

    @Override
    public List<MotPathOccurence> getStatistiqueMot(String mot) {
        List<MotPathOccurence> result = new ArrayList<>();

        // Récupérer la liste des occurrences de MotOccurrence associée au mot spécifié
        List<MotOccurrence> occurrences = index.getOrDefault(mot, new ArrayList<>());
        
        // Créer des MotPathOccurence à partir des MotOccurrence récupérées
        for (MotOccurrence occurrence : occurrences) {
            MotPathOccurence motPathOccurence = new MotPathOccurence(mot, occurrence.getMot(), occurrence.getOccurrence());
            result.add(motPathOccurence);
        }

        return result;
    }

    @Override
    public void indexer(String chemin, String mot, int occurrence) {
        // Récupérer ou initialiser la liste des occurrences de MotOccurrence associée au mot spécifié
        List<MotOccurrence> occurrences = index.getOrDefault(mot, new ArrayList<>());
        
        // Ajouter la nouvelle MotOccurrence à la liste
        occurrences.add(new MotOccurrence(chemin, occurrence));
        
        // Mettre à jour la map avec la nouvelle liste d'occurrences de MotOccurrence
        index.put(mot, occurrences);
    }
}
