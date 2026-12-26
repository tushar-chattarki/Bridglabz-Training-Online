import java.math.BigInteger;
import java.util.Scanner;

public class FactorialFor {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt();
        input.close();

        if (number <= 0) {
            System.out.println("Please enter a positive integer.");
            return;
        }

        BigInteger factorial = BigInteger.ONE;
        for (long i = 2; i <= number; i++) {
            factorial = factorial.multiply(BigInteger.valueOf(i));
        }
        System.out.println("Factorial of " + number + " is " + factorial);
    }
}
