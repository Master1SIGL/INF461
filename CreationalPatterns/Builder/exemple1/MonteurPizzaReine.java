package CreationalPatterns.Builder.exemple1;

public class MonteurPizzaReine extends MonteurPizza {

    public void monterPate() {
        pizza.setPâte("croisée");
    }

    public void monterSauce() {
        pizza.setSauce("douce");
    }

    public void monterGarniture() {
        pizza.setGarniture("jambon+champignon");
    }
}