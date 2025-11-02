package miniProjet;
import java.util.ArrayList;
import java.util.List;

public class MotOccurrence {
    
    private String mot;
    private int occurrence;
    
    public MotOccurrence(String mot, int occurrence) {
        this.mot = mot;
        this.occurrence = occurrence;
    }
    
    public String getMot() {
        return this.mot;
    }
    
    public void setMot(String mot) {
        this.mot = mot;
    }
    
    public int getOccurrence() {
        return this.occurrence;
    }
    
    public void setOccurrence(int occurrence) {
        this.occurrence = occurrence;
    }
    
    public List<MotOccurrence> motOccurrence(String mot, int occurrence) {
        List<MotOccurrence> list = new ArrayList<>();
        list.add(new MotOccurrence(mot, occurrence));
        return list;
    }
}
