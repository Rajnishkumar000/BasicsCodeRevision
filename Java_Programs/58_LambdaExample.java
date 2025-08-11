import java.util.*;
public class LambdaExample {
    public static void main(String[] args){
        List<Integer> l = Arrays.asList(3,1,4,2);
        l.sort((a,b)->a-b);
        l.forEach(System.out::println);
    }
}
