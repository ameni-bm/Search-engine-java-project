package miniProjet;

public class MotPathOccurence {
	
    private String path;
    private String mot;
    private int occurence;

    public MotPathOccurence(String mot,String path, int occurence) {
        this.mot = mot;
        this.path = path;
        this.occurence = occurence;
    }

    public String getMot() {
        return mot;
    }

    public String getPath() {
        return path;
    }

    public int getOccurence() {
        return occurence;
    }
}
