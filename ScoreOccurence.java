package miniProjet;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

public class ScoreOccurence extends Ordonnanceur { 
	
	    public List<MotOccurrence> calculerScore(Index index, List<String> requete) {
	        List<MotOccurrence> documentScore = new ArrayList<>();
	        Map<String, Integer> pathToScore = new HashMap<>();

	        for (String mot : requete) {
	            List<MotPathOccurence> res = index.getStatistiqueMot(mot);
	            for (MotPathOccurence pathOccurrence : res) {
	                    String path = pathOccurrence.getPath();
	                    // If path is not in pathToScore, initialize its score to 0
	                    pathToScore.putIfAbsent(path, 0);
	                    // If path is already in pathToScore, increment its score by 1
	                    if (pathToScore.containsKey(path)) {
	                        int currentScore = pathToScore.get(path);
	                
	                        pathToScore.put(path, currentScore + pathOccurrence.getOccurence() );
	                    }        
	            }
	        }
	        // Convert pathToScore map to documentScore list
	        for (Map.Entry<String, Integer> entry : pathToScore.entrySet()) {
	            documentScore.add(new MotOccurrence(entry.getKey(), entry.getValue()));
	        }
	        return documentScore;
	    }
	}