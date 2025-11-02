package miniProjet;
import java.util.List;
public class Document {

	    private String path;
	    private List<String> contenu;

	    // Constructeur
	    public Document(String path, List<String> contenu) {
	        this.path = path;
	        this.contenu = contenu;
	    }

	    // Getters et Setters
	    public String getPath() {
	        return path;
	    }

	    public void setPath(String path) {
	        this.path = path;
	    }

	    public List<String> getContenu() {
	        return contenu;
	    }

	    public void setContenu(List<String> contenu) {
	        this.contenu = contenu;
	    }
	}



