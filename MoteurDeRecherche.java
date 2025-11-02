package miniProjet;

import java.io.File;
import java.nio.file.Paths;
import java.util.List;

public class MoteurDeRecherche {

    private Index index;
    private DocumentReader documentReader;
    private Analyseur analyseur;
   // private Ordonnanceur ordonnanceur
    //private Trieur trieur
    

    public MoteurDeRecherche(Index index,DocumentReader documentReader,Analyseur analyseur) {
        this.index = index; // Utilisation d'une implémentation de l'index basée sur HashMap
        this.documentReader = documentReader; // Lecteur de document mot par mot
        this.analyseur =  analyseur; // Analyseur de nombre d'occurrences
        
    }

    public void index(String path) {
        File filePath = Paths.get(path).toFile();
        if (filePath.exists()) {
            if (filePath.isDirectory()) {
                System.out.println(path + " is a directory");
                indexDirectory(path);
            } else {
                System.out.println(path + " is a file");
                indexSingleDocument(path);
            }
        } else {
            System.out.println(path + " does not exist");
        }
    }

    private void indexSingleDocument(String path) {
        List<String> content = documentReader.readDocument(path);
        List<MotFrequence> occurrences = analyseur.analyser(content);
        indexDocument(path, occurrences);
    }

    private void indexDocument(String path, List<MotFrequence> occurrences) {
        for (MotFrequence occurrence : occurrences) {
            index.indexer(path, occurrence.getMot(), occurrence.getFrequence());
        }
    }

    private void indexDirectory(String path) {
        File pathFile = Paths.get(path).toFile();
        File[] files = pathFile.listFiles();
        for (File file : files) {
            if (file.isDirectory()) {
                indexDirectory(file.getAbsolutePath());
            } else {
                indexSingleDocument(file.getAbsolutePath());
            }
        }
    }

    public List<MotPathOccurence> search(String keyword) {
        return index.getStatistiqueMot(keyword);
    }

}