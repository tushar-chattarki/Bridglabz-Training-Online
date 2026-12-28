import java.util.ArrayList;
import java.util.Scanner;

public class UniqueIntersection {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] A = new int[5];
        int[] B = new int[5];

        System.out.println("Enter 5 sorted elements for Shelf A:");
        for (int i = 0; i < A.length; i++) {
            A[i] = sc.nextInt();
        }

        System.out.println("Enter 5 sorted elements for Shelf B:");
        for (int i = 0; i < B.length; i++) {
            B[i] = sc.nextInt();
        }

        ArrayList<Integer> result = new ArrayList<>();

        int i = 0;
        int j = 0;

        while (i < A.length && j < B.length) {

            if (A[i] == B[j]) {

                if (result.isEmpty() ||
                        result.get(result.size() - 1) != A[i]) {
                    result.add(A[i]);
                }

                i++;
                j++;

            } else if (A[i] < B[j]) {
                i++;
            } else {
                j++;
            }
        }

        System.out.println("Unique Shared Codes: " + result);

        sc.close();
    }
}