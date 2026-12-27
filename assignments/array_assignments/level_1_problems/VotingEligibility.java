import java.util.NoSuchElementException;
import java.util.Scanner;

public class VotingEligibility {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int[] ages = new int[10];
            int votingAge = 18;

            for (int i = 0; i < ages.length; i++) {
                System.out.print("Enter age of student " + (i + 1) + ": ");
                ages[i] = sc.nextInt();
            }

            for (int i = 0; i < ages.length; i++) {
                int age = ages[i];
                if (age < 0) {
                    System.out.println("Invalid age: " + age);
                } else if (age >= votingAge) {
                    System.out.println("The student with the age " + age + " can vote.");
                } else {
                    System.out.println("The student with the age " + age + " cannot vote.");
                }
            }
        } catch (NoSuchElementException e) {
            System.out.println("Invalid input. Please enter an integer.");
        }
    }
}
