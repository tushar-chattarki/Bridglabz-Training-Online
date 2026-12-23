import java.util.Scanner;

public class AccessChecker {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter permission code: ");
        int code = sc.nextInt();

        String view = "No";
        String edit = "No";
        String delete = "No";

        if (code % 2 == 1) {
            view = "Yes";
        }

        if ((code / 2) % 2 == 1) {
            edit = "Yes";
        }

        if ((code / 4) % 2 == 1) {
            delete = "Yes";
        }

        System.out.printf("Code %d -> View: %s | Edit: %s | Delete: %s%n",
                          code, view, edit, delete);

        sc.close();
    }
}