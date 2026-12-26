import java.util.Scanner;

public class MultiplicationTableSixToNine {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt();
        input.close();

        final int firstMultiplier = 6;
        final int lastMultiplier = 9;
        for (int i = firstMultiplier; i <= lastMultiplier; i++) {
            long product = (long) number * i;
            System.out.println(number + " * " + i + " = " + product);
        }
    }
}
