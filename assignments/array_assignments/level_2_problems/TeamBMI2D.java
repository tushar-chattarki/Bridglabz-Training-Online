import java.util.NoSuchElementException;
import java.util.Scanner;

public class TeamBMI2D {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter the number of people: ");
            int personCount = sc.nextInt();
            if (personCount <= 0) {
                System.out.println("Invalid number of people.");
                return;
            }

            double[][] personData = new double[personCount][3];
            String[] weightStatus = new String[personCount];

            for (int i = 0; i < weightStatus.length; i++) {
                System.out.print("Enter weight (kg) and height (m) for person " + (i + 1) + ": ");
                double weight = sc.nextDouble();
                double height = sc.nextDouble();
                if (weight <= 0 || height <= 0 || !Double.isFinite(weight) || !Double.isFinite(height)) {
                    System.out.println("Enter positive values for weight and height.");
                    i--;
                    continue;
                }
                personData[i][0] = weight;
                personData[i][1] = height;
            }

            for (int i = 0; i < weightStatus.length; i++) {
                personData[i][2] = personData[i][0] / (personData[i][1] * personData[i][1]);
                if (personData[i][2] < 18.5) {
                    weightStatus[i] = "Underweight";
                } else if (personData[i][2] < 25) {
                    weightStatus[i] = "Normal";
                } else if (personData[i][2] < 40) {
                    weightStatus[i] = "Overweight";
                } else {
                    weightStatus[i] = "Obese";
                }
            }

            System.out.println("Person  Height (m)  Weight (kg)  BMI  Status");
            for (int i = 0; i < weightStatus.length; i++) {
                System.out.printf("%d  %.2f  %.2f  %.2f  %s%n", i + 1,
                        personData[i][1], personData[i][0], personData[i][2], weightStatus[i]);
            }
        } catch (NoSuchElementException e) {
            System.out.println("Invalid or missing input.");
        }
    }
}
