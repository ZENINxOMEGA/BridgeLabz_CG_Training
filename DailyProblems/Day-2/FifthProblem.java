
/*
 * Three-Factor Loan Approval Risk Tier Screener
 *
 * At ApexCredit Bank, credit officers review credit score,
 * annual income, and debt-to-income percentage before
 * approving a loan application.
 *
 * Approval Rules:
 * - Credit score below 600: Rejected.
 * - Credit score 750 or above and debt ratio <= 40%:
 *   Approved (Prime 9.0%).
 * - Credit score between 600 and 749, debt ratio <= 35%,
 *   and annual income >= Rs 400000:
 *   Approved (Standard 11.5%).
 * - All other combinations: Manual Review.
 *
 * Sample Input:
 * Credit Score: 780
 * Annual Income: Rs 900000
 * Debt Ratio: 32%
 *
 * Sample Output:
 * Approved (Prime 9.0%)
 */

import java.util.Scanner;

public class FifthProblem {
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
