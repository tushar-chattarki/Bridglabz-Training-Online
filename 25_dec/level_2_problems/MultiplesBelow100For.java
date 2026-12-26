import java.util.Scanner;

public class MultiplesBelow100For {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt();
        input.close();

        final int limit = 100;
        if (number <= 0 || number >= limit) {
            System.out.println("Enter a positive integer below " + limit + ".");
            return;
        }

        for (int i = limit - 1; i >= 1; i--) {
            if (i % number == 0) {
                System.out.println(i);
            }
        }
    }
}
