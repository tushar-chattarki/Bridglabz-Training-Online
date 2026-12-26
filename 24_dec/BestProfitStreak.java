import java.util.Scanner;

public class BestProfitStreak {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the no. of days: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter daily profit/loss:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int currentSum = arr[0];
        int maxSum = arr[0];

        for (int i = 1; i < n; i++) {

            currentSum = Math.max(arr[i], currentSum + arr[i]);

            System.out.print("Current Sum : " + currentSum);

            maxSum = Math.max(maxSum, currentSum);

            System.out.print(" | Max Sum : " + maxSum);

            System.out.println("");
        }

        System.out.println("Best Unbroken Streak Total: " + maxSum);

        sc.close();
    }
}