import java.util.Scanner;

public class RocketCountdownFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the countdown start: ");
        int start = input.nextInt();
        input.close();

        for (int counter = start; counter >= 1; counter--) {
            System.out.println(counter);
        }
    }
}
