package CreationalPatterns.Builder.modifie;

public class MonteurPizzaVegetarienne {
    private Pizza pizza;
    
    public void monterPate() {
        pizza.setPâte("fine");
    }
    public void monterSauce() {
        pizza.setSauce("douce");
    }
    public void monterGarniture() {
        pizza.setGarniture("poivron+champignon+tomate");
    }
    
}
