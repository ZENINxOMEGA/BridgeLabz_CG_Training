import java.util.Scanner;

public class ThreeFactorLoanApproval {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Credit Score: ");
        int score = sc.nextInt();

        System.out.print("Enter Annual Income: Rs ");
        double income = sc.nextDouble();

        System.out.print("Enter Debt Ratio (%): ");
        double debt = sc.nextDouble();

        if (score < 600) {
            System.out.println("Rejected");
        }
        else if (score >= 750 && debt <= 40) {
            System.out.println("Approved (Prime 9.0%)");
        }
        else if (score >= 600 && score <= 749 && debt <= 35 && income >= 400000) {
            System.out.println("Approved (Standard 11.5%)");
        }
        else {
            System.out.println("Manual Review");
        }

        sc.close();
    }
}
