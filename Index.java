package miniProjet;

import java.util.List;

public interface Index {
	List<MotPathOccurence> getStatistiqueMot(String mot);
	void indexer(String path, String mot, int nombreoccurence);
}
