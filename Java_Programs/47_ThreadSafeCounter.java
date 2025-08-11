import java.util.concurrent.atomic.AtomicInteger;
public class ThreadSafeCounter {
    private AtomicInteger c = new AtomicInteger();
    public void inc(){ c.incrementAndGet(); }
    public int get(){ return c.get(); }
    public static void main(String[] args) throws Exception {
        ThreadSafeCounter t = new ThreadSafeCounter();
        Runnable r = () -> { for (int i=0;i<1000;i++) t.inc(); };
        Thread t1 = new Thread(r), t2 = new Thread(r);
        t1.start(); t2.start(); t1.join(); t2.join();
        System.out.println(t.get());
    }
}
