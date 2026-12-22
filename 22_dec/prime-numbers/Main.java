import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Integer> primes = new ArrayList<>();

        for (int i = 10; i <= 30; i++) {

            boolean isPrime = true;

            for (int j = 2; j < i; j++) {

                if (i % j == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                primes.add(i);
            }
        }

        System.out.println("Primes (10-30): " + primes
                           + " | Count: " + primes.size());
    }
}