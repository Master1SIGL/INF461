package CreationalPatterns.Builder.modifie;
public class Client {

    public static void main(String[] args) {
        //TODO Auto-generated method stub

        Directeur directeur=new Directeur();

        //construire pizza Piquante
        System.out.println("........Pizza Piquante Fabriquee......");
        System.out.println(directeur.construirePizzaPiquante());

        //construire pizza Reine
        System.out.println("........Pizza Reine Fabriquee......");
        System.out.println(directeur.construirePizzareine());

        //construire pizza Vegetarienne
        System.out.println("........Pizza Vegetarienne Fabriquee......");
        System.out.println(directeur.construirePizzaVegetarienne());
        
    }

    
}