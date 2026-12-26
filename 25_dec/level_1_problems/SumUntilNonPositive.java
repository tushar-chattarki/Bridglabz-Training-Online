import java.util.Scanner;

public class SumUntilNonPositive {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter numbers (0 or a negative number to stop):");

        double total = 0.0;
        while (true) {
            double number = input.nextDouble();
            if (number <= 0) {
                break;
            }
            total += number;
        }
        input.close();
        System.out.println("Total: " + total);
    }
}
