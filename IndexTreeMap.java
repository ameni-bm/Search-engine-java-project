package miniProjet;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;

public class IndexTreeMap implements Index {
    private TreeMap<String, List<MotPathOccurence>> index;

    public IndexTreeMap() {
        this.index = new TreeMap<>();
    }

    @Override
    public List<MotPathOccurence> getStatistiqueMot(String mot) {
        return index.getOrDefault(mot, new ArrayList<>());
    }

    @Override
    public void indexer(String path, String mot, int nombreoccurence) {
        MotPathOccurence statistic = new MotPathOccurence(mot, path, nombreoccurence);
        if (!index.containsKey(mot)) {
            index.put(mot, new ArrayList<>());
        }
        index.get(mot).add(statistic);
    }
}
