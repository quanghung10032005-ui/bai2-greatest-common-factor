import java.util.Scanner;

public class GreatestCommonFactor {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first number: ");
        int a = sc.nextInt();
        System.out.println("Enter the second number: ");
        int b = sc.nextInt();
        a = Math.abs(a);
        b = Math.abs(b);
        while (a != b) {
            if (a > b) {
                a -= b;
            } else
                b -= a;
        }
        System.out.println("The Greatest Common Factor is: " + a);
        sc.close();
    }
}