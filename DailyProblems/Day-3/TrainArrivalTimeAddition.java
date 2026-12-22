import java.util.Scanner;

public class TrainArrivalTimeAddition {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Departure Hour: ");
        int hour = sc.nextInt();

        System.out.print("Enter Departure Minute: ");
        int minute = sc.nextInt();

        System.out.print("Enter Travel Duration (minutes): ");
        int duration = sc.nextInt();

        int total = hour * 60 + minute + duration;

        int days = total / 1440;
        int remaining = total % 1440;

        int arrivalHour = remaining / 60;
        int arrivalMinute = remaining % 60;

        System.out.print("Arrival Time: ");

        if (arrivalHour < 10) {
            System.out.print("0");
        }

        System.out.print(arrivalHour + ":");

        if (arrivalMinute < 10) {
            System.out.print("0");
        }

        System.out.print(arrivalMinute);

        if (days == 0) {
            System.out.println(" (Same day)");
        }
        else if (days == 1) {
            System.out.println(" (+1 day)");
        }
        else {
            System.out.println(" (+" + days + " days)");
        }

        sc.close();
    }
}