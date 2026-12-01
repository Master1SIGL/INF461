package CreationalPatterns.AbstractFactory.cours.modifie;

public class FabriqueEssence implements IVehiculeFactory {
    @Override
    public Voiture creerVoiture() {
        return null;
    }

    @Override
    public Moto creerMoto() {
        throw new UnsupportedOperationException("Aucun constructeur Moto compatible n'est disponible.");
    }
}
