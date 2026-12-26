import java.util.Scanner;

public class YoungestAndTallest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Amar's age and height: ");
        int amarAge = input.nextInt();
        double amarHeight = input.nextDouble();
        System.out.print("Enter Akbar's age and height: ");
        int akbarAge = input.nextInt();
        double akbarHeight = input.nextDouble();
        System.out.print("Enter Anthony's age and height: ");
        int anthonyAge = input.nextInt();
        double anthonyHeight = input.nextDouble();
        input.close();

        int youngestAge = Math.min(amarAge, Math.min(akbarAge, anthonyAge));
        double tallestHeight = Math.max(amarHeight, Math.max(akbarHeight, anthonyHeight));

        if (amarAge == youngestAge) {
            System.out.println("Youngest: Amar");
        }
        if (akbarAge == youngestAge) {
            System.out.println("Youngest: Akbar");
        }
        if (anthonyAge == youngestAge) {
            System.out.println("Youngest: Anthony");
        }

        if (amarHeight == tallestHeight) {
            System.out.println("Tallest: Amar");
        }
        if (akbarHeight == tallestHeight) {
            System.out.println("Tallest: Akbar");
        }
        if (anthonyHeight == tallestHeight) {
            System.out.println("Tallest: Anthony");
        }
    }
}
