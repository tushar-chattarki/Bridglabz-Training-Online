import java.util.NoSuchElementException;
import java.util.Scanner;

public class MultiplicationTable6To9 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter an integer: ");
            int number = sc.nextInt();
            int start = 6;
            int end = 9;
            int[] multiplicationResult = new int[end - start + 1];

            for (int i = 0; i < multiplicationResult.length; i++) {
                multiplicationResult[i] = number * (start + i);
            }

            for (int i = 0; i < multiplicationResult.length; i++) {
                System.out.println(number + " * " + (start + i) + " = " + multiplicationResult[i]);
            }
        } catch (NoSuchElementException e) {
            System.out.println("Invalid input. Please enter an integer.");
        }
    }
}
