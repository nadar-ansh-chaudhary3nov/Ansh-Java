import java.util.Scanner;

public class ATMWithdrawlSystem {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Account Balance : ");
        int n = sc.nextInt();
        System.out.print("Enter Withdrawl Amount : ");
        int m = sc.nextInt();
        int min = 1000;
        if(m<=0) System.out.println("Invalid Input");
        else if(m%100!=0){
            System.out.println("Error withdrwal amount should be a multiple of 100!");
        }
        else{
            if((n-m)<min) System.out.println("Withdrwal Failure");
            else System.out.println("Withdrwal Success");
        }
    }
}
