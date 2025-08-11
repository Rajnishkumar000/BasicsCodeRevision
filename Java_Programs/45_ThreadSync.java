public class ThreadSync {
    private int count = 0;
    public synchronized void inc(){ count++; }
    public static void main(String[] args) throws Exception {
        ThreadSync ts = new ThreadSync();
        Runnable r = ()->{ for(int i=0;i<1000;i++) ts.inc(); };
        Thread t1 = new Thread(r), t2 = new Thread(r);
        t1.start(); t2.start(); t1.join(); t2.join();
        System.out.println("Count=" + ts.count);
    }
}
