package cours.modifie;



public class ProduitFactoryA extends ProduitFactory {
    protected ProduitA createProduit() {
        ProduitA produit=null;
        produit=new ProduitA();
        return produit;
    }
}