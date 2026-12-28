import java.util.Scanner;

public class TrainArrival {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter departure time (HH:MM): ");
        String time = sc.next();

        String[] parts = time.split(":");
        int hour = Integer.parseInt(parts[0]);
        int minute = Integer.parseInt(parts[1]);

        System.out.print("Enter travel duration in minutes: ");
        int duration = sc.nextInt();

        int totalMinutes = hour * 60 + minute + duration;

        int days = totalMinutes / 1440;
        int remainingMinutes = totalMinutes % 1440;

        int arrivalHour = remainingMinutes / 60;
        int arrivalMinute = remainingMinutes % 60;

        System.out.printf("Arrival Time: %02d:%02d",
                arrivalHour, arrivalMinute);

        if (days == 1) {
            System.out.print(" (+1 day)");
        } else if (days > 1) {
            System.out.print(" (+" + days + " days)");
        }

        sc.close();
    }
}