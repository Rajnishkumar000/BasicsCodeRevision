import java.util.HashMap;
public class CountChars {
    public static void main(String[] args) {
        String s = "hello world";
        HashMap<Character,Integer> m = new HashMap<>();
        for (char c: s.toCharArray()) {
            if (c==' ') continue;
            m.put(c, m.getOrDefault(c,0)+1);
        }
        System.out.println(m);
    }
}
