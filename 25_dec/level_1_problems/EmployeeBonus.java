import java.util.Scanner;

public class EmployeeBonus {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.print("Enter salary: ");
        double salary = input.nextDouble();
        System.out.print("Enter years of service: ");
        int yearsOfService = input.nextInt();
        input.close();

        final int serviceThreshold = 5;
        final double bonusRate = 0.05;
        double bonus = 0.0;
        if (yearsOfService > serviceThreshold) {
            bonus = salary * bonusRate;
        }
        System.out.printf("Bonus amount: %.2f%n", bonus);
    }
}
