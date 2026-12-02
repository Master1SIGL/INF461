package CreationalPatterns.Builder.modifie;

public class MonteurPizzaVegetarienne extends MonteurPizza {

   
    
    public void monterPate() {
        pizza.setPate("fine");
    }
    public void monterSauce() {
        pizza.setSauce("douce");
    }
    public void monterGarniture() {
        pizza.setGarniture("poivron+champignon");
    }
    
}
