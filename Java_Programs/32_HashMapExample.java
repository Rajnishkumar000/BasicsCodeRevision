import java.util.HashMap;
public class HashMapExample {
    public static void main(String[] args){
        HashMap<String,Integer> m = new HashMap<>();
        m.put("apple", 3); m.put("banana", 5);
        System.out.println(m.get("apple"));
    }
}
