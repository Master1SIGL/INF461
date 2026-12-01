package CreationalPatterns.AbstractFactory.cours.modifie;

// package modifie; // Décommente cette ligne si tes fichiers sont dans un package

public class Client {

    public static void main(String[] args) {
        
        // 1. Test avec la fabrique Électrique
        IVehiculeFactory fabriqueElectrique = new FabriqueElectrique();
        Voiture voitureElec = fabriqueElectrique.creerVoiture();
        Moto motoElec = fabriqueElectrique.creerMoto();

        // 2. Test avec la fabrique Essence
        IVehiculeFactory fabriqueEssence = new FabriqueEssence();
        Voiture voitureEssence = fabriqueEssence.creerVoiture();
        Moto motoEssence = fabriqueEssence.creerMoto();

        // 3. Test avec la fabrique Hybride
        IVehiculeFactory fabriqueHybride = new FabriqueHybride();
        Voiture voitureHybride = fabriqueHybride.creerVoiture();
        Moto motoHybride = fabriqueHybride.creerMoto();

        // Vérification que les objets sont bien créés
        System.out.println("Véhicules créés avec succès :");
        System.out.println("- " + voitureElec);
        System.out.println("- " + motoElec);
        System.out.println("- " + voitureEssence);
        System.out.println("- " + motoEssence);
        System.out.println("- " + motoHybride);
        System.out.println("- " + voitureHybride);
    }
}
