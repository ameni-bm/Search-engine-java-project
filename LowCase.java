package miniProjet;
import java.util.List;
import java.util.ArrayList;
public class LowCase extends Traiteur {
	
	public List<String> traiter(List<String> contenu){
		List<String> continuMinuscule=new ArrayList<>();
		if (contenu != null) {
			for(String mot: contenu) {
				String motMinuscule=mot.toLowerCase();
				continuMinuscule.add(motMinuscule);
			}
			
		}
		for(String mot: contenu) {
			String motMinuscule=mot.toLowerCase();
			continuMinuscule.add(motMinuscule);
		}
		return continuMinuscule;	 
	 } 
}

  