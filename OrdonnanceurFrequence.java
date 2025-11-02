package miniProjet;

import java.util.ArrayList;
import java.util.List;

public class OrdonnanceurFrequence {
    
    public List<MotOccurrence> calculerScore(Index index, List<String> requete) {
        List<MotOccurrence> resultats = new ArrayList<>();
        List<MotPathOccurence> statistiques = new ArrayList<>();
        for (String terme : requete) {
            statistiques.add(index.getStatistiqueMot(terme));
        }

        List<String> paths = new ArrayList<>();
        for (MotPathOccurence stat : statistiques) {
            paths.add(stat.getPath());
        }
        // Calculer le score pour chaque fichier
        for (String path : paths) {
            double score = calculerScoreFichier(index, path, requete);
            int roundedScore = (int) Math.round(score * 100); // Arrondi du score à l'entier le plus proche
            resultats.add(new MotOccurrence(path, roundedScore)); // Utilisation de MotOccurrence avec score entier
        }

        return resultats;
    }

    private double calculerScoreFichier(Index index, String path, List<String> requete) {
        double score = 0.0;
        int totalOccurrences = 0;
        int totalMots = 0;

        for (String terme : requete) {
            List<MotPathOccurence> statistiques = index.getStatistiqueMot(terme);
            if (statistiques != null) {
                for (MotPathOccurence statistique : statistiques) {
                    if (statistique.getPath().equals(path)) {
                        totalOccurrences += statistique.getOccurence();
                    }
                }
            }
        }

        // Création d'une instance du lecteur de document mot par mot
        DocumentReader wordByWordReader = new WordByWordDocumentReader();
        // Lecture du document
        List<String> contentWordByWord = wordByWordReader.readDocument(path);
        totalMots = contentWordByWord.size();

        if (totalMots != 0) {
            score = (double) totalOccurrences / totalMots;
        }

        return score;
    }
}

