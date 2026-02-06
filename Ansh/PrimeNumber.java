import java.util.Scanner;

public class PrimeNumber {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter first number : ");
        int n1 = input.nextInt();
        System.out.print("Enter second number : ");
        int n2 = input.nextInt();


        for(int i=n1;i<=n2;i++){
            boolean flag = true; // prime
            for(int j=2;j<=Math.sqrt(i);j++){
                if(i%j==0){
                    flag = false;
                    break;
                }
            }
            if(flag==true){
                System.out.print(i+" ");
            }

        }
    }
}
