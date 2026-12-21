
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Time: ");
        String time = sc.next();

        String[] parts = time.split(":");

        int hour = Integer.parseInt(parts[0]);
        int minute = Integer.parseInt(parts[1]);

        double hour_angle = (hour % 12) * 30 + minute * 0.5;

        double minute_angle = minute * 6;

        double angle = Math.abs(hour_angle - minute_angle);

        if (angle > 180) {
            angle = 360 - angle;
        }

        System.out.println("Smaller Hand Angle at " + time
                           + " -> " + angle + " degrees");

        sc.close();
    }
}
