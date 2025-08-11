import java.util.Scanner;
import java.math.BigInteger;
public class Factorial {
    public static BigInteger factorial(int n) {
        BigInteger res = BigInteger.ONE;
        for (int i = 2; i <= n; i++) res = res.multiply(BigInteger.valueOf(i));
        return res;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter non-negative integer: ");
        int n = sc.nextInt();
        if (n < 0) System.out.println("Undefined for negative numbers");
        else System.out.println(n + "! = " + factorial(n));
        sc.close();
    }
}
