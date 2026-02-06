import java.util.Scanner;

public class Divison {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter dividend: ");
        long m = sc.nextInt();

        System.out.print("Enter divisor: ");
        long n = sc.nextInt();

        long quotient = 0;
        long temp = 0;

        for (int i = 31; i >= 0; i--) {
            if (temp + (n << i) <= m) {
                temp = temp + (n << i);
                quotient = quotient | (1 << i);
            }
        }

        System.out.println("Quotient = " + quotient);
    }
}
