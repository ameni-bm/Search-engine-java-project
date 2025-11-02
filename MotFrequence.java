package miniProjet;

public class MotFrequence {
    
    private String mot;
    private double frequence;
    
    public MotFrequence(String mot, double frequence) {
        this.mot = mot;
        this.frequence = frequence;
    }
    
    public String getMot() {
        return this.mot;
    }
    
    public void setMot(String mot) {
        this.mot = mot;
    }
    
    public double getFrequence() {
        return this.frequence;
    }
    
    public void setFrequence(double frequence) {
        this.frequence = frequence;
    }
}