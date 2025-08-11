public class WaitNotify {
    private final Object lock = new Object();
    private boolean ready = false;
    public void waitForSignal() throws InterruptedException {
        synchronized(lock){
            while(!ready) lock.wait();
            System.out.println("Received signal");
        }
    }
    public void signal() {
        synchronized(lock){ ready = true; lock.notifyAll(); }
    }
    public static void main(String[] args) throws Exception {
        WaitNotify wn = new WaitNotify();
        Thread waiter = new Thread(() -> { try { wn.waitForSignal(); } catch(Exception e){} });
        waiter.start();
        Thread.sleep(1000);
        wn.signal();
    }
}
