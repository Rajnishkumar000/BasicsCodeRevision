import java.util.LinkedHashMap;
public class FirstNonRepeatedChar {
    public static Character firstNonRepeated(String s){
        LinkedHashMap<Character,Integer> m = new LinkedHashMap<>();
        for (char c: s.toCharArray()) m.put(c, m.getOrDefault(c,0)+1);
        for (var e: m.entrySet()) if (e.getValue()==1) return e.getKey();
        return null;
    }
    public static void main(String[] args){
        System.out.println(firstNonRepeated("swiss")); // w
    }
}
