
/*
 * Freight Cargo Multi-Zone Distance and Hazard Tariff
 *
 * At Continental Haulage, calculate freight charges based on
 * destination zone, shipment weight, hazardous cargo, and priority service.
 *
 * Zone Rates:
 * N = North = Rs 12/kg
 * S = South = Rs 15/kg
 * E = East  = Rs 18/kg
 * W = West  = Rs 14/kg
 *
 * Surcharges:
 * - Weight above 50 kg: 10% heavy-load fee.
 * - Hazardous cargo: Rs 500 safety escort fee.
 * - Priority overnight: Multiply final charge by 1.25.
 *
 * Calculate the zone base charge, heavy fee, hazard fee,
 * and final freight charge.
 */

import java.util.Scanner;

public class SecondProblem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Destination Zone (N/S/E/W): ");
        char zone = sc.next().toUpperCase().charAt(0);

        System.out.print("Enter Weight (kg): ");
        double weight = sc.nextDouble();

        System.out.print("Is Cargo Hazardous? (Yes/No): ");
        String hazardous = sc.next();

        System.out.print("Is Priority Overnight? (Yes/No): ");
        String priority = sc.next();

        double rate = 0;

        if (zone == 'N') {
            rate = 12;
        }
        else if (zone == 'S') {
            rate = 15;
        }
        else if (zone == 'E') {
            rate = 18;
        }
        else if (zone == 'W') {
            rate = 14;
        }
        else {
            System.out.println("Invalid Zone!");
            sc.close();
            return;
        }

        double baseCharge = weight * rate;
        double heavyFee = 0;
        double hazardFee = 0;

        if (weight > 50) {
            heavyFee = baseCharge * 0.10;
        }

        if (hazardous.equalsIgnoreCase("Yes")) {
            hazardFee = 500;
        }

        double total = baseCharge + heavyFee + hazardFee;

        if (priority.equalsIgnoreCase("Yes")) {
            total = total * 1.25;
        }

        System.out.println("\nZone Base Charge  : Rs " + baseCharge);
        System.out.println("Heavy Fee (10%)   : Rs " + heavyFee);
        System.out.println("Hazard Escort Fee : Rs " + hazardFee);
        System.out.println("Priority Total    : Rs " + total);

        sc.close();
    }
}
