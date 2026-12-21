import java.util.Scanner;

public class NoteMinimumBreakdown {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Paid Amount: Rs ");
        int paid = sc.nextInt();

        System.out.print("Enter Ticket Fare: Rs ");
        int fare = sc.nextInt();

        if (paid < fare) {
            System.out.println("Insufficient Amount!");
        }
        else {
            int change = paid - fare;

            System.out.println("Change Owed: Rs " + change);

            int[] notes = {500, 200, 100, 50, 20, 10, 5, 2, 1};

            for (int i = 0; i < notes.length; i++) {

                int count = change / notes[i];

                if (count > 0) {
                    System.out.println(notes[i] + "x" + count);
                }

                change = change % notes[i];
            }
        }

        sc.close();
    }
}