package CreationalPatterns.AbstractFactory.cours.modifie;

public class Voiture {
    private String type;
    private int puissance;
    
    public Voiture(String type, int puissance) {
        this.type = type;
        this.puissance = puissance;
    }
    
    public String getType() {
        return type;
    }
    
    public int getPuissance() {
        return puissance;
    }

}