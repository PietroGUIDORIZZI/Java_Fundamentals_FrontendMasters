package decision_structure;

import java.util.Scanner;

public class SalaryCalculator {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);

        double salary = 1000;
        double bonus = 200;
        int quota = 10;

        System.out.println("How many sales did the employee get this week?");
        int salesQtd = Integer.parseInt(sc.nextLine());
        sc.close();
        if(salesQtd > quota){
            System.out.println("You sold more than 10 times, you get a bonus of $ " + bonus);
            System.out.println("Your weekly salary is now: " + (salary + bonus));
        }else {
            System.out.println("You did not exceeded the sales threshold, your salary is $ " + salary);
        }

    }
}
