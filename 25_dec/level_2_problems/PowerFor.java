import java.math.BigInteger;
import java.util.Scanner;

public class PowerFor {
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
        for (long counter = 1; counter <= power; counter++) {
            result = result.multiply(base);
        }
        System.out.println(number + " raised to " + power + " is " + result);
    }
}
