package CreationalPatterns.Singleton.src.cours.exemple2;

public class TestSingleton2{

    public static void main(String[] args) {
        
        int som=Singleton2.getInstance().Somme(2, 5);
        System.out.println("la somme est: "+som);
        //une instance est déja en cour

        Singleton2 s1=Singleton2.getInstance(8, 3);
        s1.affiche();

        Singleton2 s2=Singleton2.getInstance(16, 19);
        s2.affiche();
    }
}
