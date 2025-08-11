import java.util.ArrayList;
public class ArrayListExample {
    public static void main(String[] args){
        ArrayList<String> names = new ArrayList<>();
        names.add("Rajnish"); names.add("Vani");
        for (String n: names) System.out.println(n);
    }
}
