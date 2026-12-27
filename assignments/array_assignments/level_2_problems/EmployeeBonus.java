import java.util.NoSuchElementException;
import java.util.Scanner;

public class EmployeeBonus {
    static double readValue(Scanner sc, String label, boolean allowZero) {
        while (true) {
            System.out.print(label + ": ");
            if (sc.hasNextDouble()) {
                double value = sc.nextDouble();
                if (Double.isFinite(value) && (value > 0 || (allowZero && value == 0))) {
                    return value;
                }
            } else {
                sc.next();
            }
            System.out.println("Invalid " + label + ". Please try again.");
        }
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            double[] salaries = new double[10];
            double[] yearsOfService = new double[salaries.length];
            double[] bonuses = new double[salaries.length];
            double[] newSalaries = new double[salaries.length];
            double totalOldSalary = 0;
            double totalBonus = 0;
            double totalNewSalary = 0;

            for (int i = 0; i < salaries.length; i++) {
                System.out.println("Employee " + (i + 1));
                salaries[i] = readValue(sc, "Salary", false);
                yearsOfService[i] = readValue(sc, "Years of service", true);
            }

            for (int i = 0; i < salaries.length; i++) {
                double bonusRate = 0.02;
                if (yearsOfService[i] > 5) {
                    bonusRate = 0.05;
                }
                bonuses[i] = salaries[i] * bonusRate;
                newSalaries[i] = salaries[i] + bonuses[i];
                totalOldSalary += salaries[i];
                totalBonus += bonuses[i];
                totalNewSalary += newSalaries[i];
            }

            System.out.println("Employee  Old salary  Bonus  New salary");
            for (int i = 0; i < salaries.length; i++) {
                System.out.printf("%d  %.2f  %.2f  %.2f%n", i + 1, salaries[i], bonuses[i], newSalaries[i]);
            }
            System.out.printf("Total old salary: %.2f%n", totalOldSalary);
            System.out.printf("Total bonus: %.2f%n", totalBonus);
            System.out.printf("Total new salary: %.2f%n", totalNewSalary);
        } catch (NoSuchElementException e) {
            System.out.println("Invalid or missing input.");
        }
    }
}
