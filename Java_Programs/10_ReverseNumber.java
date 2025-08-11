import java.util.Scanner;
public class ReverseNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter integer: ");
        long n = sc.nextLong(); long orig = n;
        boolean neg = n < 0;
        if (neg) n = -n;
        long rev = 0;
        while (n > 0) { rev = rev*10 + (n%10); n /= 10; }
        if (neg) rev = -rev;
        System.out.println("Reverse of " + orig + " is " + rev);
        sc.close();
    }
}
