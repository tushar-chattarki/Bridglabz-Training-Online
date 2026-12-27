import java.util.NoSuchElementException;
import java.util.Scanner;

public class LargestDigitsDynamicArray {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter a non-negative integer: ");
            String number = sc.next();
            if (!number.matches("[0-9]+")) {
                System.out.println("Invalid number.");
                return;
            }

            int maxDigit = 10;
            int[] digits = new int[maxDigit];
            int index = 0;

            for (int i = number.length() - 1; i >= 0; i--) {
                if (index == maxDigit) {
                    maxDigit += 10;
                    int[] temp = new int[maxDigit];
                    for (int j = 0; j < digits.length; j++) {
                        temp[j] = digits[j];
                    }
                    digits = temp;
                }
                digits[index] = number.charAt(i) - '0';
                index++;
            }

            int largest = -1;
            int secondLargest = -1;
            for (int i = 0; i < index; i++) {
                if (digits[i] > largest) {
                    secondLargest = largest;
                    largest = digits[i];
                } else if (digits[i] < largest && digits[i] > secondLargest) {
                    secondLargest = digits[i];
                }
            }

            System.out.println("Largest digit: " + largest);
            if (secondLargest == -1) {
                System.out.println("No second distinct digit.");
            } else {
                System.out.println("Second largest digit: " + secondLargest);
            }
        } catch (NoSuchElementException e) {
            System.out.println("Invalid or missing input.");
        }
    }
}
