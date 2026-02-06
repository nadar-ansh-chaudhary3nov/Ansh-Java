import java.util.Scanner;

public class ElectricityBillGenerator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();

        double bill = 0;
        double finalBill = 0;
        double remainingUnits = 0;
        if(n<=100) {
            bill = (n * 2) + 150;
            System.out.println("Your bill is " + bill);
        }
        else if(n>100 && n<=200){
                bill = (100*2);
                remainingUnits = n-100;
                bill = bill + (remainingUnits*3) + 150;
                System.out.println("Your bill is "+bill);
            }
        else if(n>200){
                bill = (100*2);
                bill = bill + (100*3);
                remainingUnits = n-200;
                bill = bill + (remainingUnits*5) + 150;
            System.out.println("Your bill is "+bill);
            }
    }
}
