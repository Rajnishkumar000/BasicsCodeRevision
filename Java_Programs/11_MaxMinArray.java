public class MaxMinArray {
    public static void main(String[] args) {
        int[] arr = {5, 2, 9, -1, 7, 2};
        int max = arr[0], min = arr[0];
        for (int v : arr) { if (v > max) max = v; if (v < min) min = v; }
        System.out.println("Max=" + max + ", Min=" + min);
    }
}
