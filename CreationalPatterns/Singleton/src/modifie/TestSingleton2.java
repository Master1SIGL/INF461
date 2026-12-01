package CreationalPatterns.Singleton.src.modifie;

public class TestSingleton2{

    public static void main(String[] args) {
        
        float som=Singleton3.getInstance().mult(2, 5);
        System.out.println("la somme est: "+som);
        //une instance est déja en cour

        Singleton3 s1=Singleton3.getInstance(8, 3);
        s1.affiche();

        Singleton3 s2=Singleton3.getInstance(16, 19);
        s2.affiche();
    }
}
