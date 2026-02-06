import java.util.Scanner;

public class Add {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        int sum=0,carry = b;
        while(carry!=0){
            sum = a^b;
            carry = (a&b)<<1;

            a = sum;
            b = carry;
        }
        System.out.println("Sum is: "+a);
    }
}
