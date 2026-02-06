import java.util.Scanner;

public class ReverseSumCount {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Please enter the number :");
        int n=input.nextInt();
        int rev = 0;
        int count = 0;
        int sum = 0;
        int i = 0;
        while(n!=0){
           int rem = n%10;
           count++;
           sum = sum + rem;
           rev = rev*10+rem;
           n=n/10;
        }
        System.out.println("Reversed Number is :"+rev);
        System.out.println("Sum of digit of number is :"+sum);
        System.out.println("Number of digit is :"+count);
    }
}
