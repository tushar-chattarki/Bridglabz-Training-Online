import java.util.Scanner;

public class ThermostatEnergyMode {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter season (Summer 'S' / Winter 'W'): ");
        String season = sc.next();

        System.out.print("Enter room temperature: ");
        int temp = sc.nextInt();

        String mode;
        String seasonName;

        switch (season) {
            case "S":
                seasonName = "Summer";

                if (temp > 28) {
                    mode = "High Cool";
                } else if (temp >= 23) {
                    mode = "Eco Cool";
                } else {
                    mode = "Fan Only";
                }
                break;

            case "W":
                seasonName = "Winter";

                if (temp < 16) {
                    mode = "High Heat";
                } else if (temp <= 22) {
                    mode = "Eco Heat";
                } else {
                    mode = "Fan Only";
                }
                break;

            default:
                System.out.println("Invalid season");
                sc.close();
                return;
        }

        System.out.printf("Season: %s | Temp: %d C -> Mode: %s%n",
                          seasonName, temp, mode);

        sc.close();
    }
}