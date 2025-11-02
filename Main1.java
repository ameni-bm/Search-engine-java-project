package miniProjet;

import java.util.ArrayList;
import java.util.List;
public class Main1 {
    
    public static void main(String[] args) {
        // Création d'une liste de mots de test
        List<String> contenu = new ArrayList<>();
        contenu.add("hello");
        contenu.add("world");
        contenu.add("hello");
        contenu.add("java");
        contenu.add("world");
        contenu.add("programming");
        
        // Création d'une instance de NombreOccurrence
        Analyseur nombreOccurrence = new AnalyseFrequence();
        
        // Appel de la méthode analyser pour obtenir les occurrences de chaque mot
        List<MotFrequence> resultats = nombreOccurrence.analyser(contenu);
        
        // Affichage des résultats
        System.out.println("Occurrences de chaque mot :");
        for (MotFrequence mo : resultats) {
            System.out.println(mo.getMot() + ": " + mo.getFrequence());
        }
    }
}