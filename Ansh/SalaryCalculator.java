import java.util.Scanner;

public class SalaryCalculator {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double salary = sc.nextInt();
        double basicSalary = salary;
        if(salary >= 30000){
            salary = (salary*0.2) + (salary*0.15);
        }
        else{
            salary = (salary*0.10) + (salary*0.08);
        }
        double netSalary = basicSalary + salary - (basicSalary*.12);
        System.out.println("Net Salary: "+netSalary);
    }
}
