import java.util.*;
import java.util.stream.*;
public class Java8Streams {
    public static void main(String[] args){
        List<Integer> l = Arrays.asList(1,2,3,4,5);
        List<Integer> squared = l.stream().filter(x->x%2==1).map(x->x*x).collect(Collectors.toList());
        System.out.println(squared);
    }
}
