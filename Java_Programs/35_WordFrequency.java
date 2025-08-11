import java.util.*;
public class WordFrequency {
    public static void main(String[] args){
        String s = "this is a test this is";
        String[] parts = s.split("\\s+");
        Map<String,Integer> m = new HashMap<>();
        for (String p: parts) m.put(p, m.getOrDefault(p,0)+1);
        System.out.println(m);
    }
}
