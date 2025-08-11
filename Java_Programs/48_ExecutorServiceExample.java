import java.util.concurrent.*;
public class ExecutorServiceExample {
    public static void main(String[] args) throws Exception {
        ExecutorService ex = Executors.newFixedThreadPool(3);
        for (int i=0;i<5;i++) {
            final int id = i;
            ex.submit(() -> System.out.println("Task " + id + " run by " + Thread.currentThread().getName()));
        }
        ex.shutdown();
    }
}
