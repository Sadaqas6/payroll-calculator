package com.Pluralsight;

import java.util.Scanner;

public class PayrollCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter the hours worked: ");
        double hoursWorked = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter your pay rate: ");
        double payRate = sc.nextInt();
        sc.nextLine();

        double grossPay = hoursWorked * payRate;

        System.out.println("\nName: " + name);
        System.out.println("Gross Pay: $" + grossPay);



    }
}
