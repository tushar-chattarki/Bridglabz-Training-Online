import java.util.NoSuchElementException;
import java.util.Scanner;

public class NumberClassification {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int[] numbers = new int[5];
            System.out.println("Enter five integers:");
            for (int i = 0; i < numbers.length; i++) {
                numbers[i] = sc.nextInt();
            }

            for (int i = 0; i < numbers.length; i++) {
                int number = numbers[i];
                if (number < 0) {
                    System.out.println(number + " is negative.");
                } else if (number == 0) {
                    System.out.println("0 is zero.");
                } else if (number % 2 == 0) {
                    System.out.println(number + " is positive and even.");
                } else {
                    System.out.println(number + " is positive and odd.");
                }
            }

            int first = numbers[0];
            int last = numbers[numbers.length - 1];
            if (first > last) {
                System.out.println("The first number is greater than the last number.");
            } else if (first < last) {
                System.out.println("The first number is less than the last number.");
            } else {
                System.out.println("The first and last numbers are equal.");
            }
        } catch (NoSuchElementException e) {
            System.out.println("Invalid input. Please enter an integer.");
        }
    }
}
