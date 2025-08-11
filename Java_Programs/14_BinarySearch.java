import java.util.Arrays;
public class BinarySearch {
    public static int binarySearch(int[] a, int key){
        int l=0,r=a.length-1;
        while (l<=r) {
            int m = l + (r-l)/2;
            if (a[m] == key) return m;
            if (a[m] < key) l = m+1; else r = m-1;
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] a = {1,2,3,5,8,13};
        System.out.println(binarySearch(a,5));
    }
}
