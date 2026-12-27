import java.util.NoSuchElementException;
import java.util.Scanner;

public class DigitFrequency {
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

            int[] frequency = new int[10];
            for (int i = 0; i < digits.length; i++) {
                frequency[digits[i]]++;
            }

            for (int i = 0; i < frequency.length; i++) {
                System.out.println("Frequency of " + i + ": " + frequency[i]);
            }
        } catch (NoSuchElementException e) {
            System.out.println("Invalid or missing input.");
        }
    }
}
