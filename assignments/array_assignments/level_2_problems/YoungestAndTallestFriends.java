import java.util.NoSuchElementException;
import java.util.Scanner;

public class YoungestAndTallestFriends {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String[] names = {"Amar", "Akbar", "Anthony"};
            int[] ages = new int[names.length];
            double[] heights = new double[names.length];

            for (int i = 0; i < names.length; i++) {
                System.out.print("Enter age and height in cm for " + names[i] + ": ");
                ages[i] = sc.nextInt();
                heights[i] = sc.nextDouble();
                if (ages[i] <= 0 || heights[i] <= 0 || !Double.isFinite(heights[i])) {
                    System.out.println("Enter a positive age and height.");
                    return;
                }
            }

            int youngestAge = ages[0];
            double tallestHeight = heights[0];
            for (int i = 1; i < names.length; i++) {
                if (ages[i] < youngestAge) {
                    youngestAge = ages[i];
                }
                if (heights[i] > tallestHeight) {
                    tallestHeight = heights[i];
                }
            }

            for (int i = 0; i < names.length; i++) {
                if (ages[i] == youngestAge) {
                    System.out.println("Youngest: " + names[i]);
                }
                if (heights[i] == tallestHeight) {
                    System.out.println("Tallest: " + names[i]);
                }
            }
        } catch (NoSuchElementException e) {
            System.out.println("Invalid or missing input.");
        }
    }
}
