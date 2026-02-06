import java.util.Objects;
import java.util.Scanner;

public class LoginAuthentication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String username = "KuchBhi";
        String password = "1234";

        int i = 0;
        while(i<3){
            System.out.print("Enter Username:");
            String s1 = sc.nextLine();
            System.out.print("Enter Password:");
            String s2 = sc.nextLine();

            if((Objects.equals(s1, username)) && (Objects.equals(s2, password))){
                System.out.println("Login Successful");
                break;
            }
            else{
                i++;
                System.out.println("Wrong Username or Password "+(3-i)+" chances left!");
            }
            if(i==3) System.out.println("Too many failed attempts !Account Locked!");
        }
    }
}
