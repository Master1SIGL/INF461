package CreationalPatterns.Builder.modifie;

public class Directeur {

    //construire Pizza Piquante
    public Pizza construirePizzaPiquante() {
        MonteurPizza monteur = new MonteurPizzaPiquante();
        return monteur.getPizza();
    }

    //construire pizza reine
    public Pizza construirePizzareine() {
        MonteurPizza monteur = new MonteurPizzaReine();
        return monteur.getPizza();
    }
    
    //construire pizza Vegetarienne
    public Pizza construirePizzaVegetarienne() {
        MonteurPizza monteur = new MonteurPizzaVegetarienne();
        return monteur.getPizza();
    }
}