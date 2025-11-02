package miniProjet;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

		public class Trieur {

		    // Méthode pour trier une liste de CheminScore en ordre descendant selon les scores
		    public void trierResultat(List<MotOccurrence> res) {
		        // Définir un comparateur personnalisé pour comparer les CheminScore par score (ordre descendant)
		        Comparator<MotOccurrence> comparator = new Comparator<MotOccurrence>() {
		            @Override
		            public int compare(MotOccurrence cs1, MotOccurrence cs2) {
		                // Comparer les scores dans l'ordre descendant
		                return Integer.compare(cs2.getOccurrence(), cs1.getOccurrence());
		            }
		        };

		        // Trier la liste en utilisant le comparateur personnalisé
		        Collections.sort(res, comparator);
		    }
		}
