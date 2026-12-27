import java.util.NoSuchElementException;
import java.util.Scanner;

public class StudentGrades {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter the number of students: ");
            int studentCount = sc.nextInt();
            if (studentCount <= 0) {
                System.out.println("Invalid number of students.");
                return;
            }

            int[] physics = new int[studentCount];
            int[] chemistry = new int[studentCount];
            int[] maths = new int[studentCount];
            double[] percentages = new double[studentCount];
            char[] grades = new char[studentCount];

            for (int i = 0; i < grades.length; i++) {
                System.out.print("Enter physics, chemistry and maths marks for student " + (i + 1) + ": ");
                physics[i] = sc.nextInt();
                chemistry[i] = sc.nextInt();
                maths[i] = sc.nextInt();
                if (physics[i] < 0 || physics[i] > 100 || chemistry[i] < 0 || chemistry[i] > 100
                        || maths[i] < 0 || maths[i] > 100) {
                    System.out.println("Enter all three marks again between 0 and 100.");
                    i--;
                }
            }

            for (int i = 0; i < percentages.length; i++) {
                percentages[i] = (physics[i] + chemistry[i] + maths[i]) / 3.0;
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
                        physics[i], chemistry[i], maths[i], percentages[i], grades[i]);
            }
        } catch (NoSuchElementException e) {
            System.out.println("Invalid or missing input.");
        }
    }
}
