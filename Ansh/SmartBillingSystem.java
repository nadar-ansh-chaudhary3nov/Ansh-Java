import java.util.Scanner;
public class SmartBillingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double p = sc.nextInt();
        double q = sc.nextInt();

        double bill = p*q;
        double discount = 0;

        if(bill>=5000){

            discount = bill*0.1;
            bill = bill - discount;
        }
        else if(bill>=2000 && bill<5000){
            discount = bill*0.05;
            bill = bill - discount;
        }
        else {
            bill = bill - discount;
        }

        double finalbill = bill + (bill*0.18);

        System.out.println("Your bill is : "+finalbill);
    }
}

