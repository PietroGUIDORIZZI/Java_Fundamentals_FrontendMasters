package basics;

import java.util.Scanner;

public class GrossPayCalculator {
    public static void main(String[] args){
        System.out.println("How many hours did you work?");
        Scanner sc = new Scanner(System.in);

        int hours = Integer.parseInt(sc.nextLine());

        System.out.println("What is your hourly pay rate?");
        double rate = Double.parseDouble(sc.nextLine());

        sc.close();


        double payRate = hours * rate;
        System.out.println("Gross Pay: " + payRate);
    }
}
