public class LinearSearch {
    public static int linearSearch(int[] a, int key){
        for (int i=0;i<a.length;i++) if (a[i]==key) return i;
        return -1;
    }
    public static void main(String[] args) {
        int[] a = {4,2,7,1};
        System.out.println(linearSearch(a,7)); // prints index
    }
}
