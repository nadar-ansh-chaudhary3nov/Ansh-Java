import java.util.Scanner;

public class Multiply {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        int res = 0;

        while(b!=0){

            if((b & 1)!=0){
                int x = res;
                int y = a;

                while(y!=0){
                    int sum = x^y;
                    int carry = (x & y)<<1;

                    x = sum;
                    y = carry;
                }
                res = x;
            }
            a<<=1;
            b>>=1;
        }
        System.out.println("Product is : "+res);
    }
}
