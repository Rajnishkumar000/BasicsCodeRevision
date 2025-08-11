class A {
    A(){ this(10); System.out.println("default"); }
    A(int x){ System.out.println("param:"+x); }
}
public class ConstructorChaining {
    public static void main(String[] args){
        new A();
    }
}
