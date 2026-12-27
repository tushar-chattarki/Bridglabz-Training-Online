import java.util.NoSuchElementException;
import java.util.Scanner;

public class StudentGrades2D {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter the number of students: ");
            int studentCount = sc.nextInt();
            if (studentCount <= 0) {
                System.out.println("Invalid number of students.");
                return;
            }

            int[][] marks = new int[studentCount][3];
            double[] percentages = new double[studentCount];
            char[] grades = new char[studentCount];

            for (int i = 0; i < grades.length; i++) {
                System.out.print("Enter physics, chemistry and maths marks for student " + (i + 1) + ": ");
                marks[i][0] = sc.nextInt();
                marks[i][1] = sc.nextInt();
                marks[i][2] = sc.nextInt();
                if (marks[i][0] < 0 || marks[i][0] > 100 || marks[i][1] < 0 || marks[i][1] > 100
                        || marks[i][2] < 0 || marks[i][2] > 100) {
                    System.out.println("Enter all three marks again between 0 and 100.");
                    i--;
                }
            }

            for (int i = 0; i < percentages.length; i++) {
                percentages[i] = (marks[i][0] + marks[i][1] + marks[i][2]) / 3.0;
                if (percentages[i] >= 80) {
                    grades[i] = 'A';
                } else if (percentages[i] >= 70) {
                    grades[i] = 'B';
                } else if (percentages[i] >= 60) {
                    grades[i] = 'C';
                } else if (percentages[i] >= 50) {
                    grades[i] = 'D';
                } else if (percentages[i] >= 40) {
                    grades[i] = 'E';
                } else {
                    grades[i] = 'R';
                }
            }

            System.out.println("Student  Physics  Chemistry  Maths  Percentage  Grade");
            for (int i = 0; i < grades.length; i++) {
                System.out.printf("%d  %d  %d  %d  %.2f%%  %c%n", i + 1,
                        marks[i][0], marks[i][1], marks[i][2], percentages[i], grades[i]);
            }
        } catch (NoSuchElementException e) {
            System.out.println("Invalid or missing input.");
        }
    }
}
