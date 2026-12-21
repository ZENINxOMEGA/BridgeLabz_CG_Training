import java.util.Scanner;

public class WaterSupplyCommercialBill {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Water Usage (kL): ");
        double usage = sc.nextDouble();

        double charge;
        double rebate = 0;
        double levy = 0;

        if (usage <= 20) {
            charge = usage * 15;
        }
        else if (usage <= 50) {
            charge = 300 + (usage - 20) * 28;
        }
        else {
            charge = 300 + 840 + (usage - 50) * 42;
        }

        if (usage < 15) {
            rebate = 100;
        }
        else if (usage > 60) {
            levy = charge * 0.12;
        }

        double total = charge + levy - rebate;

        System.out.println("Usage Charge: Rs " + charge);

        if (usage < 15) {
            System.out.println("Rebate: Rs " + rebate);
        }
        else if (usage > 60) {
            System.out.println("Levy (12%): Rs " + levy);
        }

        System.out.println("Total: Rs " + total);

        sc.close();
    }
}