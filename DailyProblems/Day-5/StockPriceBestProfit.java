
/*
 * Stock Price Single Buy-Then-Sell Best Profit
 *
 * Given an array of daily stock prices, find the
 * maximum profit from a single buy and sell transaction.
 *
 * Conditions:
 * 1. Buy before selling.
 * 2. Track the minimum buying price.
 * 3. Calculate and store the maximum profit.
 * 4. Return 0 if no profitable trade is possible.
 *
 * Sample Input:
 * Daily Prices: [70, 15, 50, 30, 65, 40]
 *
 * Sample Output:
 * Best Trade Profit: Rs 50 (Buy @ Rs 15, Sell @ Rs 65)
 */

import java.util.Scanner;

public class StockPriceBestProfit {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] arr = new int[6];

        System.out.println("Enter the stock prices for 6 days:");

        for (int i = 0; i < 6; i++) {
            arr[i] = sc.nextInt();
        }

        int minPrice = arr[0];
        int maxProfit = 0;

        int buyPrice = 0;
        int sellPrice = 0;

        for (int i = 1; i < 6; i++) {

            int profit = arr[i] - minPrice;

            if (profit > maxProfit) {
                maxProfit = profit;
                buyPrice = minPrice;
                sellPrice = arr[i];
            }

            if (arr[i] < minPrice) {
                minPrice = arr[i];
            }
        }

        if (maxProfit > 0) {
            System.out.println("Best Trade Profit: Rs " + maxProfit
                    + " (Buy @ Rs " + buyPrice
                    + ", Sell @ Rs " + sellPrice + ")");
        } else {
            System.out.println("Best Trade Profit: Rs 0");
        }

        sc.close();
    }
}
