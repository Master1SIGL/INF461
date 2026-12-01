package CreationalPatterns.Builder.exemple1;

public class Directeur {
    //construire pizza reine
    public Object construirePizzareine() {
        MonteurPizza pizzap=new MonteurPizzaPiquante();

        return pizzap.getPizza();
          
    }
    //construire Pizza Piquante
    public Object construirePizzaReine() {
        MonteurPizza pizzaPiquante=new MonteurPizzaPiquante();

        return pizzaPiquante.getPizza();
    }
}