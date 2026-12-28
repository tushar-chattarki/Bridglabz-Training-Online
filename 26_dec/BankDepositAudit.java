import java.util.Scanner;

public class BankDepositAudit {
    
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int[] deposits = new int[5];

        System.out.println("Enter 5 deposit amounts:");
        for (int i = 0; i < deposits.length; i++) {
            deposits[i] = sc.nextInt();
        }

        int total = 0;
        int canceledSlip = 0;
        int freezeCode = 99999;

        for ( int deposit : deposits ) {
            if ( deposit == canceledSlip ) {
                System.out.println("Skipped Canceled Slip.");
            }

            if ( deposit == freezeCode ) {
                System.out.println("Emergency Freeze Triggered!");
                break;
            }

            total += deposit;
        }

        System.out.println("Audited Valid Total: Rs " + total);

        sc.close();
    }
}
