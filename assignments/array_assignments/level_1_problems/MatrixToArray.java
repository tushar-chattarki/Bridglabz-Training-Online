import java.util.NoSuchElementException;
import java.util.Scanner;

public class MatrixToArray {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter the number of rows: ");
            int rows = sc.nextInt();
            System.out.print("Enter the number of columns: ");
            int columns = sc.nextInt();
            if (rows <= 0 || columns <= 0 || (long) rows * columns > Integer.MAX_VALUE) {
                System.out.println("Invalid matrix dimensions.");
                return;
            }

            int[][] matrix = new int[rows][columns];
            System.out.println("Enter the matrix elements row by row:");
            for (int i = 0; i < matrix.length; i++) {
                for (int j = 0; j < matrix[i].length; j++) {
                    matrix[i][j] = sc.nextInt();
                }
            }

            int[] array = new int[rows * columns];
            int index = 0;
            for (int i = 0; i < matrix.length; i++) {
                for (int j = 0; j < matrix[i].length; j++) {
                    array[index] = matrix[i][j];
                    index++;
                }
            }

            System.out.print("One-dimensional array: ");
            for (int i = 0; i < array.length; i++) {
                System.out.print(array[i] + " ");
            }
            System.out.println();
        } catch (NoSuchElementException e) {
            System.out.println("Invalid input. Please enter an integer.");
        }
    }
}
