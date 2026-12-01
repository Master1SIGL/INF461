package CreationalPatterns.AbstractFactory.cours.modifie;

public class Moto {
    private String type;
    private int puissance;
    
    public Moto(String type, int puissance) {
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
