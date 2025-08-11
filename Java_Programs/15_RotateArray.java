import java.util.Arrays;
public class RotateArray {
    public static int[] rotateLeft(int[] a, int k){
        int n = a.length; k %= n;
        int[] res = new int[n];
        for (int i=0;i<n;i++) res[i] = a[(i+k)%n];
        return res;
    }
    public static void main(String[] args){
        int[] a = {1,2,3,4,5};
        System.out.println(Arrays.toString(rotateLeft(a,2)));
    }
}
