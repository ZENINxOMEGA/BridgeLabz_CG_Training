/*
 * Annual Personal Income Tax Progressive Slab Calculator
 *
 * At Summit Advisory, tax consultant Priya prepares quick annual tax estimates
 * for salaried clients. Calculate tax using this four-band progressive schedule:
 *   - Income up to Rs 300000: 0%
 *   - Income from Rs 300001 to Rs 700000: 5%
 *   - Income from Rs 700001 to Rs 1200000: 10%
 *   - Income above Rs 1200000: 15%
 * Add a 4% health-and-education cess to the calculated base tax.
 *
 * Calculate the base tax, cess, total annual tax, and net take-home income.
 *
 * Sample Input:
 * Annual Taxable Income: Rs 1400000.00
 *
 * Sample Output:
 * Base Tax       : Rs 100000.00
 * Cess (4%)      : Rs 4000.00
 * Total Tax      : Rs 104000.00
 * Net Take-Home  : Rs 1296000.00
 */


import java.util.Scanner;

public class FirstProblem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Annual Income: ");
        double income = sc.nextDouble();

        double baseTax = 0;

        if (income > 1200000) {
            baseTax = 20000 + 50000 + (income - 1200000) * 0.15;
        }
        else if (income > 700000) {
            baseTax = 20000 + (income - 700000) * 0.10;
        }
        else if (income > 300000) {
            baseTax = (income - 300000) * 0.05;
        }

        double cess = baseTax * 0.04;
        double totalTax = baseTax + cess;
        double netIncome = income - totalTax;

        System.out.printf("Base Tax       : Rs %.2f%n", baseTax);
        System.out.printf("Cess (4%%)      : Rs %.2f%n", cess);
        System.out.printf("Total Tax      : Rs %.2f%n", totalTax);
        System.out.printf("Net Take-Home  : Rs %.2f%n", netIncome);

        sc.close();
    }
}

