
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Current Date: ");
        String date = sc.next();

        String[] parts = date.split("-");

        int day = Integer.parseInt(parts[0]);
        int month = Integer.parseInt(parts[1]);
        int year = Integer.parseInt(parts[2]);

        int max_days = 31;

        if (month == 2) {

            if (year % 400 == 0 || 
                (year % 4 == 0 && year % 100 != 0)) {
                max_days = 29;
            } else {
                max_days = 28;
            }

        } else if (month == 4 || month == 6 ||
                   month == 9 || month == 11) {
            max_days = 30;
        }

        day++;

        if (day > max_days) {
            day = 1;
            month++;
        }

        if (month > 12) {
            month = 1;
            year++;
        }

        System.out.printf("Next Date: %02d-%02d-%04d%n",
                          day, month, year);

        sc.close();
    }
}
