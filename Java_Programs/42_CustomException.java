class MyException extends Exception { MyException(String m){ super(m); } }
public class CustomException {
    public static void check(int x) throws MyException {
        if (x < 0) throw new MyException("Negative not allowed");
    }
    public static void main(String[] args){
        try { check(-1); } catch (MyException e) { System.out.println(e.getMessage()); }
    }
}
