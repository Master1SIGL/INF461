package CreationalPatterns.Builder.modifie;

public class Directeur {
    //construire pizza reine
    public Object construirePizzareine() {
        MonteurPizzaPiquante pizzap=new MonteurPizzaPiquante();

        return pizzap.getPizza();
          
    }
    //construire Pizza Piquante
    public Object construirePizzaReine() {
        MonteurPizzaPiquante pizzaPiquante=new MonteurPizzaPiquante();

        return pizzaPiquante.getPizza();
    }
    //construire pizza Vegetarienne
    public Object construirePizzaVegetarienne() {
        MonteurPizzaVegetarienne pizzaVegetarienne=new MonteurPizzaVegetarienne();

        return pizzaVegetarienne.getPizza();
    }
}
