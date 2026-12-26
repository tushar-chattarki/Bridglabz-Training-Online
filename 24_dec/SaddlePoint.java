import java.util.Scanner;

public class SaddlePoint {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the no. of rows: ");
        int rows = sc.nextInt();

        System.out.print("Enter the no. of cols: ");
        int cols = sc.nextInt();

        int[][] arr = new int[rows][cols];

        System.out.println("Enter " + (rows * cols) + " elements:");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        boolean found = false;

        for (int i = 0; i < rows; i++) {

            int min = arr[i][0];
            int minCol = 0;

            // minimum element in the row
            for (int j = 1; j < cols; j++) {
                if (arr[i][j] < min) {
                    min = arr[i][j];
                    minCol = j;
                }
            }

            boolean isSaddle = true;

            // Check if row minimum is unique
            for (int j = 0; j < cols; j++) {
                if (j != minCol && arr[i][j] == min) {
                    isSaddle = false;
                    break;
                }
            }

            // Check if maximum in its column
            for (int j = 0; j < rows; j++) {
                if (arr[j][minCol] > min) {
                    isSaddle = false;
                    break;
                }
            }

            if (isSaddle) {
                System.out.println("Saddle Point: " + min +
                    " at (Row " + (i + 1) +
                    ", Col " + (minCol + 1) + ")");

                found = true;
            }
        }

        if (!found) {
            System.out.println("No Saddle Point found.");
        }

        sc.close();
    }
}