import java.util.Scanner;

public class HotelRoomTariff {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter room type (S/D/U): ");
        String room = sc.next();

        System.out.print("Enter number of nights: ");
        int nights = sc.nextInt();

        System.out.print("Peak Season (Yes/No): ");
        boolean peakSeason = sc.next().equalsIgnoreCase("Yes");

        System.out.print("Weekend (Yes/No): ");
        boolean weekend = sc.next().equalsIgnoreCase("Yes");

        System.out.print("Breakfast (Yes/No): ");
        boolean breakfast = sc.next().equalsIgnoreCase("Yes");

        double rate = 0;

        switch (room) {
            case "S":
                rate = 2500;
                break;

            case "D":
                rate = 4000;
                break;

            case "U":
                rate = 7000;
                break;

            default:
                System.out.println("Invalid room type");
                sc.close();
                return;
        }

        if (peakSeason) {
            rate += rate * 0.25;
        }

        if (weekend) {
            rate += 500;
        }

        if (breakfast) {
            rate += 350;
        }

        double total = rate * nights;

        System.out.printf("Nightly Rate: Rs %.2f%n", rate);
        System.out.printf("%d-Night Total: Rs %.2f%n", nights, total);

        sc.close();
    }
}