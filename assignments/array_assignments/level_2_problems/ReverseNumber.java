import java.util.NoSuchElementException;
import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter a non-negative integer: ");
            String number = sc.next();
            if (!number.matches("[0-9]+")) {
                System.out.println("Invalid number.");
                return;
            }

            int count = number.length();
            int[] digits = new int[count];
            for (int i = 0; i < digits.length; i++) {
                digits[i] = number.charAt(i) - '0';
            }

            int[] reversedDigits = new int[count];
            for (int i = 0; i < digits.length; i++) {
                reversedDigits[i] = digits[digits.length - 1 - i];
            }

            System.out.print("Reversed number: ");
            for (int i = 0; i < reversedDigits.length; i++) {
                System.out.print(reversedDigits[i]);
            }
            System.out.println();
        } catch (NoSuchElementException e) {
            System.out.println("Invalid or missing input.");
        }
    }
}
