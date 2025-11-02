package miniProjet;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class AnalyseFrequence extends Analyseur {
    
    public List<MotFrequence> analyser(List<String> contenu) {
        Map<String, Integer> occurrenceMap = new HashMap<>();
        List<MotFrequence> result = new ArrayList<>();
        Set<String> motsUniques = new HashSet<>();

        // Compter les occurrences de chaque mot dans le contenu
        for (String word : contenu) {
            occurrenceMap.put(word, occurrenceMap.getOrDefault(word, 0) + 1);
            motsUniques.add(word); // Ajouter le mot à l'ensemble des mots uniques
        }

        // Calculer les fréquences pour chaque mot
        int totalUniqueWords = motsUniques.size(); // Nombre total de mots uniques
        for (Map.Entry<String, Integer> entry : occurrenceMap.entrySet()) {
            String word = entry.getKey();
            int occurrence = entry.getValue();
            double frequency = (double) occurrence / totalUniqueWords; // Conversion en double
            result.add(new MotFrequence(word, frequency));
        }

        return result;
    }
}
