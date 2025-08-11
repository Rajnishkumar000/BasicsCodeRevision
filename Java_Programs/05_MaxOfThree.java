import java.util.Scanner;
public class MaxOfThree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter x: ");
        double x = sc.nextDouble();
        System.out.print("Enter y: ");
        double y = sc.nextDouble();
        System.out.print("Enter z: ");
        double z = sc.nextDouble();
        double max = Math.max(x, Math.max(y, z));
        System.out.println("Largest: " + max);
        sc.close();
    }
}
