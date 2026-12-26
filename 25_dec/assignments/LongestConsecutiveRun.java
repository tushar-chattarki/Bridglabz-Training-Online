import java.util.Arrays;
import java.util.Scanner;

public class LongestConsecutiveRun {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] numbers = new int[6];

        System.out.println("Enter 6 badge numbers:");
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = sc.nextInt();
        }

        Arrays.sort(numbers);

        int currentRun = 1;
        int longestRun = 1;

        for (int i = 1; i < numbers.length; i++) {

            if (numbers[i] == numbers[i - 1]) {
                continue;
            }

            if (numbers[i] == numbers[i - 1] + 1) {
                currentRun++;
            } else {
                currentRun = 1;
            }

            longestRun = Math.max(longestRun, currentRun);
        }

        System.out.println("Longest Consecutive Run Length: "
                + longestRun);

        sc.close();
    }
}