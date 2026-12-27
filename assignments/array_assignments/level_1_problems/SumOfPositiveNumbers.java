import java.util.NoSuchElementException;
import java.util.Scanner;

public class SumOfPositiveNumbers {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            double[] numbers = new double[10];
            double total = 0.0;
            int index = 0;

            while (true) {
                if (index == numbers.length) {
                    break;
                }
                System.out.print("Enter a number (0 or negative to stop): ");
                double number = sc.nextDouble();
                if (!Double.isFinite(number)) {
                    System.out.println("Invalid number.");
                    return;
                }
                if (number <= 0) {
                    break;
                }
                numbers[index] = number;
                index++;
            }

            System.out.print("Numbers: ");
            for (int i = 0; i < index; i++) {
                System.out.print(numbers[i] + " ");
                total += numbers[i];
            }
            System.out.println();
            System.out.println("Total = " + total);
        } catch (NoSuchElementException e) {
            System.out.println("Invalid input. Please enter a number.");
        }
    }
}
