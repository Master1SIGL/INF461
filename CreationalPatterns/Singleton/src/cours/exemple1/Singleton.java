package CreationalPatterns.Singleton.src.cours.exemple1;

public final class Singleton {
    private static Singleton instance = null;
    //D'autre attributs, classiques et non "static".
    private  String attribut1;
    private  int attribut2;
    //Constructeur de l'objet.
    private Singleton(){
        //La présence d'un constructeur privé supprime le constructeur public par défaut.
        super();
    }
    //Méthode renvoyant une instance de la classe Singleton
    public static Singleton getInstance()
    {
        if (instance == null){
            instance = new Singleton();
        }
        return instance;
    }
    //D'autres méthodes classique et non "static".
    public   void op1(int x, int y, int z){
        attribut1 = "bonjour";
        System.out.println("op1: x= "+x+" y= "+y+" z= "+z);
    }
    public  void op2(int x, int y, int z){ 
        attribut2 = x + y + z;
        System.out.println("op2: x= "+x+" y= "+y+" z= "+z);
    }
    
}
