package CreationalPatterns.Builder.modifie;
public class Client {

    public static void main(String[] args) {
        //TODO Auto-generated method stub

        Directeur directeur=new Directeur();

        //construire pizza reine
        System.out.println("........Pizza Reine Fabriquée......");
        System.out.println(directeur.construirePizzaReine());

        //construire une autre pizza reine
        System.out.println("........Pizza Reine Fabriquée......");
        System.out.println(directeur.construirePizzaReine());

        //construire pizza vegetarienne
        System.out.println("........Pizza Vegetarienne Fabriquée......");
        System.out.println(directeur.construirePizzaVegetarienne());
        
    }

    
}