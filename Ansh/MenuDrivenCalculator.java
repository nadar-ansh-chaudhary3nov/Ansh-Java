import java.util.Scanner;

public class MenuDrivenCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Please enter first number :");
        int n1 = input.nextInt();
        System.out.print("Please enter second number :");
        int n2 = input.nextInt();
        System.out.print("Please choose a number between 1 to 5 :");
        int choice = input.nextInt();
        switch(choice){
            case 1:
                System.out.println(n1+n2);
                break;
            case 2:
                System.out.println(n1-n2);
                break;
            case 3:
                System.out.println(n1*n2);
                break;
            case 4:
                if(n2!=0) System.out.println(n1/n2);
                else System.out.println("Error");
                break;
            case 5:
                System.out.println(n1%n2);
                break;
                default:
                    System.out.println("Invalid choose number between 1 to 5");
        }
    }
}
