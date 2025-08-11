public class Singleton {
    private static Singleton inst;
    private Singleton(){}
    public static Singleton getInstance(){
        if (inst==null) inst = new Singleton();
        return inst;
    }
    public static void main(String[] args){
        Singleton s1 = Singleton.getInstance();
        Singleton s2 = Singleton.getInstance();
        System.out.println(s1==s2);
    }
}
