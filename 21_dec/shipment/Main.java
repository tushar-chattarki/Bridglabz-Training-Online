import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter the weight of shipment: ");
        int weight = sc.nextInt();
        sc.nextLine();

        System.out.println("Priority ( y | n )");
        String priority = sc.nextLine();

        System.out.println("Hazardous ( y | n )");
        String hazardous = sc.nextLine();

        System.out.println("Zone ( N | S | E | W )");
        String zone = sc.nextLine();

        int cost = 0;

        if ( zone.equalsIgnoreCase("n") ) {
            cost = 12;
        } else if ( zone.equalsIgnoreCase("s") ) {
            cost = 15;
        } else if ( zone.equalsIgnoreCase("e") ) {
            cost = 18;
        } else if ( zone.equalsIgnoreCase("w") ) {
            cost = 14;
        }

        double total_cost = weight * cost;

        if ( weight > 50 ) {
            total_cost = total_cost + (total_cost * 0.1);
        }

        if ( hazardous.equalsIgnoreCase("y")) {
            total_cost = total_cost + 500; 
        }

        if ( priority.equalsIgnoreCase("y")) {
            total_cost = total_cost * 1.25;
        }

        System.out.println("Total Cost :" + total_cost);

        sc.close();

    }
}