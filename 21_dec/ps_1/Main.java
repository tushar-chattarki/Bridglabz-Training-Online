
// Annual Personal Income Tax Progressive Slab Calculator

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Salary: ");
        int income = sc.nextInt();

        double base_tax = 0;

        System.out.println("Income: " + income);

        if (income <= 300000) {
            base_tax = 0;

        } else if (income <= 700000) {
            base_tax = (income - 300000) * 0.05;

        } else if (income <= 1200000) {
            base_tax = 20000 + (income - 700000) * 0.10;

        } else {
            base_tax = 70000 + (income - 1200000) * 0.15;
        }

        System.out.println("Base Tax: " + base_tax);

        double cess = base_tax * 0.04;

        System.out.println("Cess Tax: " + cess);

        double total_tax = base_tax + cess;

        System.out.println("Total Tax: " + total_tax);

        double inhand_salary = income - total_tax;

        System.out.println("Net Take Home: " + inhand_salary);

        sc.close();
    }
}
