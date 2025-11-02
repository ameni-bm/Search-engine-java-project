package miniProjet;
import java.util.ArrayList;
import java.util.List;
public class IndexListTriple implements Index {
    private List<MotPathOccurence> index;

    public IndexListTriple(List<MotPathOccurence> index) {
        this.index = index;
    }

    public  List<MotPathOccurence> getStatistiqueMot(String mot) {
    	List<MotPathOccurence> result = new ArrayList<MotPathOccurence>();
        for (MotPathOccurence statistique : index) { 
            if (statistique.getMot().equals(mot)) { 
                String path = statistique.getPath();
                int occurrence = statistique.getOccurence();
                MotPathOccurence stat = new MotPathOccurence(mot,path,occurrence);
                
                result.add(stat);
            }
        }
		return result ; 
    }
    public void indexer(String path, String mot, int nombreoccurence) {
        MotPathOccurence statistic = new MotPathOccurence(mot, path, nombreoccurence);
        if (!index.contains(statistic)) {
            index.add(statistic);
        }
    }
}

