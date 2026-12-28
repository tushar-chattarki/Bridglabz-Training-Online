import java.util.Scanner;

public class BorderSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int rows = 3;
        int cols = 4;

        int[][] grid = new int[rows][cols];

        System.out.println("Enter elements of the 3x4 grid:");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                grid[i][j] = sc.nextInt();
            }
        }

        int borderSum = 0;
        int interiorSum = 0;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                if (i == 0 || i == rows - 1 ||
                    j == 0 || j == cols - 1) {

                    borderSum += grid[i][j];

                } else {
                    interiorSum += grid[i][j];
                }
            }
        }

        System.out.println("Outer Border Sum: " + borderSum);
        System.out.println("Interior Sum: " + interiorSum);

        sc.close();
    }
}