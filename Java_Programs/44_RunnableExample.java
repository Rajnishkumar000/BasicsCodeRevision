public class RunnableExample {
    public static void main(String[] args){
        Runnable r = () -> System.out.println("Runnable running: " + Thread.currentThread().getName());
        new Thread(r).start();
    }
}
