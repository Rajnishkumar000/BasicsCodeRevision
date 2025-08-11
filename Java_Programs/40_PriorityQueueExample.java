import java.util.*;
public class PriorityQueueExample {
    public static void main(String[] args){
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.add(5); pq.add(1); pq.add(3);
        while(!pq.isEmpty()) System.out.println(pq.poll());
    }
}
