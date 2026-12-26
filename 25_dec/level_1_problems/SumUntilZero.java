import java.util.Scanner;

public class SumUntilZero {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter numbers (0 to stop):");
        double number = input.nextDouble();

        double total = 0.0;
        while (number != 0) {
            total += number;
            number = input.nextDouble();
        }
        input.close();
        System.out.println("Total: " + total);
    }
}
