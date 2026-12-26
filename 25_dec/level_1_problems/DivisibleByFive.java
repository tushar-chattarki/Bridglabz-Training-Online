import java.util.Scanner;

public class DivisibleByFive {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt();
        input.close();

        final int divisor = 5;
        boolean divisible = number % divisor == 0;
        System.out.println("Is the number " + number + " divisible by " + divisor + "? " + divisible);
    }
}
