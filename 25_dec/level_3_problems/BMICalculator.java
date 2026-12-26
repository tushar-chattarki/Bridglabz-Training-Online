import java.util.Scanner;

public class BMICalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter weight in kg and height in cm: ");
        double weight = input.nextDouble();
        double height = input.nextDouble();
        input.close();

        if (weight <= 0 || height <= 0) {
            System.out.println("Weight and height must be positive.");
            return;
        }

        double heightInMeters = height / 100;
        double bmi = weight / (heightInMeters * heightInMeters);
        bmi = Math.round(bmi * 10) / 10.0;
        String status;

        if (bmi < 18.5) {
            status = "Underweight";
        } else if (bmi < 25) {
            status = "Normal";
        } else if (bmi < 40) {
            status = "Overweight";
        } else {
            status = "Obese";
        }

        System.out.println("BMI: " + bmi);
        System.out.println("Status: " + status);
    }
}
