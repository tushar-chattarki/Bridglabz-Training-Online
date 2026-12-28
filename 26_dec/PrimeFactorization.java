import java.util.ArrayList;
import java.util.Scanner;

public class PrimeFactorization {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();
        int n = number;

        ArrayList<Integer> factors = new ArrayList<>();

        for (int d = 2; d <= Math.sqrt(n); d++) {
            while (n % d == 0) {
                factors.add(d);
                n = n / d;
            }
        }

        if (n > 1) {
            factors.add(n);
        }

        System.out.println("Prime Factors of " + number
                + ": " + factors);

        sc.close();
    }
}