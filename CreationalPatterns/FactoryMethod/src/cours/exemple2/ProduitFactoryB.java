package cours.exemple2;

public class ProduitFactoryB extends ProduitFactory {
    protected Produit createProduit() {
        Produit produit=null;
        produit=new ProduitB();
        return produit;
    }
    
}
