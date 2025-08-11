public class GenericMethod {
    public static <T> void printArray(T[] a){
        for (T x : a) System.out.print(x + " ");
        System.out.println();
    }
    public static void main(String[] args){
        Integer[] a = {1,2,3}; printArray(a);
    }
}
