import java.util.Arrays;
import java.util.LinkedHashSet;
public class RemoveDuplicatesArray {
    public static void main(String[] args) {
        Integer[] a = {2,3,2,1,3};
        LinkedHashSet<Integer> set = new LinkedHashSet<>(Arrays.asList(a));
        System.out.println(set);
    }
}
