package miniProjet;
import java.util.List;

public abstract class Ordonnanceur{
	
	public abstract List<MotOccurrence> calculerScore(Index index, List<String> requete);
}
	
  