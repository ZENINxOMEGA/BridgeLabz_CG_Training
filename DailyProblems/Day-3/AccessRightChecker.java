import java.util.Scanner;

public class AccessRightChecker {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Permission Code: ");
        int code = sc.nextInt();

        String view, edit, delete;

        if (code < 0 || code > 7) {
            System.out.println("Invalid Permission Code!");
            sc.close();
            return;
        }

        if (code == 1 || code == 3 || code == 5 || code == 7) {
            view = "Yes";
        }
        else {
            view = "No";
        }

        if (code == 2 || code == 3 || code == 6 || code == 7) {
            edit = "Yes";
        }
        else {
            edit = "No";
        }

        if (code == 4 || code == 5 || code == 6 || code == 7) {
            delete = "Yes";
        }
        else {
            delete = "No";
        }

        System.out.println("Code " + code + " -> View: " + view
                           + " | Edit: " + edit
                           + " | Delete: " + delete);

        sc.close();
    }
}