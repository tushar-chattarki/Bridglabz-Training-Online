import java.util.HashSet;
import java.util.Scanner;

public class FirstRepeatingElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] codes = new int[7];

        System.out.println("Enter 7 batch codes:");
        for (int i = 0; i < codes.length; i++) {
            codes[i] = sc.nextInt();
        }

        HashSet<Integer> visited = new HashSet<>();

        for (int i = 0; i < codes.length; i++) {
            if (visited.contains(codes[i])) {
                System.out.println("First Repeat Found: "
                        + codes[i] + " (at Position " + (i + 1) + ")");

                sc.close();
                return;
            }

            visited.add(codes[i]);
        }

        System.out.println("No Repeating Element Found");

        sc.close();
    }
}