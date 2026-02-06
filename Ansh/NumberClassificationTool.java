import java.util.Scanner;

public class NumberClassificationTool {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if(n<0) System.out.println("Negative number");
        if(n>0) System.out.println("Positive number");
        if(n%2==0) System.out.println("Even number");
        if(n%2!=0) System.out.println("Odd number");
        if(n%5==0 && n%7==0)  System.out.println("Number is divisible by 5 and 7");
        else System.out.println("Number is not divisible by 5 and 7");

    }
}
