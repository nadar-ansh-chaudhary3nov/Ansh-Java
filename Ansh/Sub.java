import java.util.Scanner;

public class Sub {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        System.out.print("Enter second number: ");
        int b = sc.nextInt();
        int diff = 0;

        diff = a+(~b+1);
        System.out.println("Difference is : "+diff);
    }
}
