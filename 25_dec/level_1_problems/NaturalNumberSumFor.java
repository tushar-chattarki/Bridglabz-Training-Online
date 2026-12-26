import java.util.Scanner;

public class NaturalNumberSumFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt();
        input.close();

        if (number <= 0) {
            System.out.println("The number " + number + " is not a natural number");
            return;
        }

        long sum = number * (number + 1L) / 2;

        long loopSum = 0;
        for (long i = 1; i <= number; i++) {
            loopSum += i;
        }

        boolean matches = sum == loopSum;
        System.out.println("Formula sum: " + sum);
        System.out.println("Loop sum: " + loopSum);
        System.out.println("Do the sums match? " + matches);
    }
}
