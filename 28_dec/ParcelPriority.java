import java.util.Scanner;

public class ParcelPriority {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Is the parcel fragile ( Y / N ): ");
        String fragile = sc.next();

        System.out.print("Is the parcel perishable ( Y / N ): ");
        String perishable = sc.next();

        System.out.print("Is the parcel express ( Y / N ): ");
        String express = sc.next();

        System.out.print("Enter distance in km: ");
        double distance = sc.nextDouble();

        int score = 0;
        String tier;

        if (fragile.equalsIgnoreCase("y")) {
            score += 40;
        }

        if (perishable.equalsIgnoreCase("y")) {
            score += 50;
        }

        if (express.equalsIgnoreCase("y")) {
            score += 30;
        }

        if (distance > 200) {
            score += 20;
        }

        if (score >= 80) {
            tier = "Tier-1 Urgent";
        } else if (score >= 40) {
            tier = "Tier-2 Fast";
        } else {
            tier = "Tier-3 Standard";
        }

        System.out.println("Priority Score: " + score
                + " | Tier: " + tier);

        sc.close();
    }
}