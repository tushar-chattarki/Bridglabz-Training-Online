import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter two numbers followed by an operator (+, -, *, /): ");
        double first = input.nextDouble();
        double second = input.nextDouble();
        String op = input.next();
        input.close();

        switch (op) {
            case "+":
                System.out.println(first + second);
                break;
            case "-":
                System.out.println(first - second);
                break;
            case "*":
                System.out.println(first * second);
                break;
            case "/":
                if (second == 0) {
                    System.out.println("Cannot divide by zero.");
                } else {
                    System.out.println(first / second);
                }
                break;
            default:
                System.out.println("Invalid Operator");
        }
    }
}
