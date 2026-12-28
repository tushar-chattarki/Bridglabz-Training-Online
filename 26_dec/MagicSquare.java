import java.util.Scanner;

public class MagicSquare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] grid = new int[3][3];

        System.out.println("Enter the elements of the 3x3 grid:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                grid[i][j] = sc.nextInt();
            }
        }

        int targetSum = grid[0][0] + grid[0][1] + grid[0][2];

        for (int i = 0; i < 3; i++) {
            int rowSum = 0;
            int colSum = 0;

            for (int j = 0; j < 3; j++) {
                rowSum += grid[i][j];
                colSum += grid[j][i];
            }

            if (rowSum != targetSum || colSum != targetSum) {
                System.out.println("Not Magic");
                sc.close();
                return;
            }
        }

        int primarySum = 0;
        int secondarySum = 0;

        for (int i = 0; i < 3; i++) {
            primarySum += grid[i][i];
            secondarySum += grid[i][2 - i];
        }

        if (primarySum != targetSum || secondarySum != targetSum) {
            System.out.println("Not Magic");
            sc.close();
            return;
        }

        System.out.println("Magic Square Check: Valid (Target Sum: "
                + targetSum + ")");

        sc.close();
    }
}