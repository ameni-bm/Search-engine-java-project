package miniProjet;

import java.util.List;
import java.util.ArrayList;
public class MainLecteur {
    public static void main(String[] args) {
        // Create an instance of WordByWordDocumentReader or LineByLineDocumentReader
        DocumentReader documentReader = new WordByWordDocumentReader(); // or new LineByLineDocumentReader();

        // Create an instance of ContenirMaxReq
        ContenirMaxReq ordonnanceur = new ContenirMaxReq();
     // Create an instance of Analyseur
        Analyseur analyseur = new NombreOccurrence();


        // Create an instance of Index to store document statistics
        Index index = new Index(new ArrayList<MotPathOccurence>());

        // Read and process the first document
        List<String> documentContent1 = documentReader.readDocument("C:\\Users\\amani\\Documents\\java project\\tres_petit_corpus\\10.txt");
        
		List<MotOccurrence> motEtOccurrence1 = analyseur.analyser(documentContent1);
        for (MotOccurrence mo : motEtOccurrence1) {
            index.indexer("C:\\Users\\amani\\Documents\\java project\\tres_petit_corpus\\10.txt", mo.getMot(), mo.getOccurrence());
        }

        // Read and process the second document
        List<String> documentContent2 = documentReader.readDocument("C:\\Users\\amani\\Documents\\java project\\tres_petit_corpus\\16.txt");
        List<MotOccurrence> motEtOccurrence2 = analyseur.analyser(documentContent2);
        for (MotOccurrence mo : motEtOccurrence2) {
            index.indexer("C:\\Users\\amani\\Documents\\java project\\tres_petit_corpus\\16.txt", mo.getMot(), mo.getOccurrence());
        }

        // Read and process the third document
        List<String> documentContent3 = documentReader.readDocument("C:\\Users\\amani\\Documents\\java project\\tres_petit_corpus\\12.txt");
        List<MotOccurrence> motEtOccurrence3 = analyseur.analyser(documentContent3);
        for (MotOccurrence mo : motEtOccurrence3) {
            index.indexer("C:\\Users\\amani\\Documents\\java project\\tres_petit_corpus\\12.txt", mo.getMot(), mo.getOccurrence());
        }

        // Define a query
        List<String> query = List.of("galaxy", "is", "until");

        // Calculate scores for the documents based on the query using ContenirMaxReq
        List<MotOccurrence> scores = ordonnanceur.calculerScore(index, query);

        // Print the scores for each document
        for (MotOccurrence score : scores) {
            System.out.println("Path: " + score.getMot() + ", Score: " + score.getOccurrence());
        }
    }
}
