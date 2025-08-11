import java.util.concurrent.*;
public class CallableFuture {
    public static void main(String[] args) throws Exception {
        ExecutorService ex = Executors.newSingleThreadExecutor();
        Future<Integer> f = ex.submit(() -> { Thread.sleep(200); return 42; });
        System.out.println(f.get());
        ex.shutdown();
    }
}
