package CreationalPatterns.Singleton.src.modifie;

public final class Singleton3 {
    private static Singleton3 instance=null;
    public int x;
    public int y;

    private Singleton3() {
        super();
    }
    private Singleton3(int x2, int y2) {
        //TODO Auto-generated constructo stub
        this.x=x2;
        this.y=y2;
    }

    public static Singleton3 getInstance() {
        if(instance==null) {
            instance=new Singleton3();

        }
        return instance;
    }
    public static Singleton3 getInstance(int x, int y) {
        if(instance==null) {
            instance=new Singleton3(x,y);
        }
        return instance;
    }
    public int Somme(int x,int y) {
        return x+y;
    }
    public float moyenne(int x,int y) {
        return Somme(x,y)/2;
    }
    public float mult(int x,int y) {
        return x*y;
    }
    public void affiche() {
        System.out.println("/n je suis une instance et mes valeurs sont: x= "+this.x+" et y="+this.y);
    }

    //redéfinir la méthode clone pour empêcher son utilisation
    @Override 
    public Object clone() throws CloneNotSupportedException{
        throw new CloneNotSupportedException();
    }
    
}


