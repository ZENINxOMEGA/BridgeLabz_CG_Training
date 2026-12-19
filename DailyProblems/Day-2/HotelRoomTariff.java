import java.util.Scanner;

public class HotelRoomTariff {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Room Type (S/D/U): ");
        char room = sc.next().toUpperCase().charAt(0);

        System.out.print("Enter Number of Nights: ");
        int nights = sc.nextInt();

        System.out.print("Peak Season (Yes/No): ");
        String peak = sc.next();

        System.out.print("Weekend (Yes/No): ");
        String weekend = sc.next();

        System.out.print("Breakfast (Yes/No): ");
        String breakfast = sc.next();

        double rate = 0;

        if (room == 'S') {
            rate = 2500;
        }
        else if (room == 'D') {
            rate = 4000;
        }
        else if (room == 'U') {
            rate = 7000;
        }
        else {
            System.out.println("Invalid Room Type!");
            sc.close();
            return;
        }

        if (peak.equalsIgnoreCase("Yes")) {
            rate = rate + rate * 0.25;
        }

        if (weekend.equalsIgnoreCase("Yes")) {
            rate = rate + 500;
        }

        if (breakfast.equalsIgnoreCase("Yes")) {
            rate = rate + 350;
        }

        double total = rate * nights;

        System.out.println("Nightly Rate : Rs " + rate);
        System.out.println(nights + "-Night Total: Rs " + total);

        sc.close();
    }
}
    