import java.util.*;
public class HashSetIteration {
    public static void main(String[] args){
        Set<String> s = new HashSet<>(Arrays.asList("a","b","c"));
        Iterator<String> it = s.iterator();
        while (it.hasNext()) System.out.println(it.next());
    }
}
