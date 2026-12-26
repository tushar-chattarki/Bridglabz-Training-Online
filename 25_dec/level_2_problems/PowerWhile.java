import java.math.BigInteger;
import java.util.Scanner;

public class PowerWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt();
        System.out.print("Enter the power: ");
        int power = input.nextInt();
        input.close();

        if (number <= 0 || power <= 0) {
            System.out.println("Please enter two positive integers.");
            return;
        }

        BigInteger base = BigInteger.valueOf(number);
        BigInteger result = BigInteger.ONE;
        int counter = 0;
        while (counter < power) {
            result = result.multiply(base);
            counter++;
        }
        System.out.println(number + " raised to " + power + " is " + result);
    }
}
