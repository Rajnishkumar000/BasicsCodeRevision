public class DeadlockDemo {
    private final Object a = new Object();
    private final Object b = new Object();
    public void t1() { synchronized(a) { try{Thread.sleep(50);}catch(Exception e){} synchronized(b){ } } }
    public void t2() { synchronized(b) { try{Thread.sleep(50);}catch(Exception e){} synchronized(a){ } } }
    public static void main(String[] args) {
        DeadlockDemo d = new DeadlockDemo();
        new Thread(d::t1).start();
        new Thread(d::t2).start();
        System.out.println("Possible deadlock demo (threads may hang)");
    }
}
