
/*
 * Calendar Next-Day Date Rollover Calculator
 *
 * Calculate tomorrow's date from the given day, month, and year.
 *
 * Month Length Rule:
 * - 31 days: January, March, May, July, August, October, December
 * - 30 days: April, June, September, November
 * - February: 28 days or 29 days in a leap year.
 *
 * Year Rollover:
 * December 31 moves to January 1 of the next year.
 *
 * Calculate the exact next calendar date.
 */

import java.util.Scanner;

public class ThirdProblem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Day: ");
        int day = sc.nextInt();

        System.out.print("Enter Month: ");
        int month = sc.nextInt();

        System.out.print("Enter Year: ");
        int year = sc.nextInt();

        int daysInMonth = 0;

        if (month == 1 || month == 3 || month == 5 ||
            month == 7 || month == 8 || month == 10 || month == 12) {
            daysInMonth = 31;
        }
        else if (month == 4 || month == 6 || month == 9 || month == 11) {
            daysInMonth = 30;
        }
        else if (month == 2) {
            if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) {
                daysInMonth = 29;
            }
            else {
                daysInMonth = 28;
            }
        }
        else {
            System.out.println("Invalid Month!");
            sc.close();
            return;
        }

        if (day < 1 || day > daysInMonth) {
            System.out.println("Invalid Date!");
            sc.close();
            return;
        }

        day++;

        if (day > daysInMonth) {
            day = 1;
            month++;
        }

        if (month > 12) {
            month = 1;
            year++;
        }

        System.out.println("Next Date: " + day + "-" + month + "-" + year);

        sc.close();
    }
}
