package miniProjet;

import java.util.Scanner;
//import java.util.HashMap;

import java.util.List;
//import java.util.Map;
import java.util.ArrayList;
public class Main {
    
    public static void main(String[] args) {
        // Création d'une liste d'index vide
    	List<MotPathOccurence> index = new ArrayList<>();
        
        // Création d'une instance de Index
        Index indexObj = new IndexListTriple(index);
        
        // Indexation de quelques mots avec des statistiques
        indexObj.indexer("document1.txt", "apple", 3);
        indexObj.indexer("document1.txt", "orange", 3);
        indexObj.indexer("document2.txt", "apple", 1);
        indexObj.indexer("document3.txt", "onion", 4);
        indexObj.indexer("document4.txt", "apple", 4);
        indexObj.indexer("document4.txt", "orange", 4);
        indexObj.indexer("document4.txt", "onion", 4);
        indexObj.indexer("document3.txt", "banana", 4);
        indexObj.indexer("document5.txt", "tomato", 4);
        
        
        // Récupération des statistiques pour un mot spécifique

        // Demander à l'utilisateur de saisir un mot
        System.out.println("Veuillez saisir un mot : ");
        try (Scanner scanner = new Scanner(System.in)) {
            String motRecherche = scanner.nextLine(); // Lire la prochaine ligne d'entrée comme un String
            List<MotPathOccurence> statistiques = indexObj.getStatistiqueMot(motRecherche);
            
            // Affichage des statistiques
            if (statistiques != null && !statistiques.isEmpty()) {
                System.out.println("Statistiques pour le mot '" + motRecherche + "':");
                for (MotPathOccurence stat : statistiques) {
                    System.out.println("Document: " + stat.getPath() + ", Occurrences: " + stat.getOccurence());
                }
            } else {
                System.out.println("Le mot '" + motRecherche + "' n'a pas été trouvé dans l'index.");
            }
        }
    
        List<String> req = new ArrayList<>();
        req.add("apple");
        req.add("orange");
        req.add("onion");
    
        List<MotOccurrence> docScore = new ArrayList<>();
        Ordonnanceur r = new OrdonnanceurFrequence(); // Correction de l'instanciation de ContenirMaxReq
        docScore = r.calculerScore(indexObj, req);
        Trieur t = new Trieur();
        t.trierResultat(docScore);
        for (MotOccurrence m : docScore) {
            System.out.println("Le document: " + m.getMot() + " a le score: " + m.getOccurrence()); 	
        }
     
        
    }
}
