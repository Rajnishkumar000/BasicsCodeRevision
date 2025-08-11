public class ReverseWords {
    public static String reverseEachWord(String s){
        String[] parts = s.split("\\s+");
        StringBuilder out = new StringBuilder();
        for (int i=0;i<parts.length;i++){
            out.append(new StringBuilder(parts[i]).reverse());
            if (i<parts.length-1) out.append(" ");
        }
        return out.toString();
    }
    public static void main(String[] args){
        System.out.println(reverseEachWord("Hello world Java")); // olleH dlrow avaJ
    }
}
