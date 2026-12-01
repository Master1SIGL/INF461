package CreationalPatterns.Builder.modifie;

public class MonteurPizzaPiquante extends MonteurPizza {

    public void monterPate() {
        pizza.setPate(pate:"feuilletée");
    }
    public void monterSauce(){
        pizza.setSauce(sauce:"piquante");
    }
    public void monterGarniture() {
        pizza.setGarniture(garniture:"pepperoni+salami");
    }
    
}
