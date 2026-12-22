import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        int[] arr = {0, 14, 0, 28, 9, 0, 35};

        int pos = 0;

        // Move non-zero elements to the left
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                arr[pos] = arr[i];
                pos++;
            }
        }

        // Fill remaining positions with zeros
        while (pos < arr.length) {
            arr[pos] = 0;
            pos++;
        }

        System.out.println("Compacted Row: " + Arrays.toString(arr));
    }
}