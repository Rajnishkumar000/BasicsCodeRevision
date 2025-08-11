public class TryCatchFinally {
    public static void main(String[] args){
        try {
            int a = 5/0;
        } catch (ArithmeticException e) {
            System.out.println("Caught: " + e);
        } finally {
            System.out.println("Finally block");
        }
    }
}
