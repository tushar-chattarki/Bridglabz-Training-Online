public class Main {
    public static void main(String[] args) {

        int[] units = {180, 220, 195, 310, 275, 200};

        int total = 0;
        int max = units[0];
        int peakMonth = 1;
        int count = 0;

        for (int i = 0; i < units.length; i++) {
            total = total + units[i];

            if (units[i] > max) {
                max = units[i];
                peakMonth = i + 1;
            }
        }

        double average = (double) total / units.length;

        for (int i = 0; i < units.length; i++) {
            if (units[i] > average) {
                count++;
            }
        }

        System.out.printf("6-Month Average: %.2f units%n", average);
        System.out.println("Peak Month: Month " + peakMonth + " (" + max + " units)");
        System.out.println("Above-Average Mos: " + count);
    }
}