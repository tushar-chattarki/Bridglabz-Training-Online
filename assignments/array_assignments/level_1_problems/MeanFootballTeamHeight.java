import java.util.NoSuchElementException;
import java.util.Scanner;

public class MeanFootballTeamHeight {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            double[] heights = new double[11];
            double totalHeight = 0.0;

            for (int i = 0; i < heights.length; i++) {
                System.out.print("Enter height of player " + (i + 1) + ": ");
                heights[i] = sc.nextDouble();
                if (heights[i] <= 0 || !Double.isFinite(heights[i])) {
                    System.out.println("Invalid height.");
                    return;
                }
            }

            for (int i = 0; i < heights.length; i++) {
                totalHeight += heights[i];
            }
            double meanHeight = totalHeight / heights.length;
            System.out.println("Mean height of the football team = " + meanHeight);
        } catch (NoSuchElementException e) {
            System.out.println("Invalid input. Please enter a number.");
        }
    }
}
