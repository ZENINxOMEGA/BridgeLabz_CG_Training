
/*
 * Clock Angle Between Hour and Minute Hands
 *
 * Calculate the smaller angle between the hour hand
 * and minute hand of an analog clock.
 *
 * Hand Positions:
 * Hour Angle = (hour % 12) * 30 + minute * 0.5
 * Minute Angle = minute * 6
 *
 * Smaller Angle:
 * Find the absolute difference between both angles.
 * If the difference is greater than 180, subtract it from 360.
 */

import java.util.Scanner;

public class FourthProblem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Hour: ");
        int hour = sc.nextInt();

        System.out.print("Enter Minute: ");
        int minute = sc.nextInt();

        if (hour < 0 || hour > 23 || minute < 0 || minute > 59) {
            System.out.println("Invalid Time!");
            sc.close();
            return;
        }

        double hourAngle = (hour % 12) * 30 + minute * 0.5;
        double minuteAngle = minute * 6;

        double angle = Math.abs(hourAngle - minuteAngle);

        if (angle > 180) {
            angle = 360 - angle;
        }

        System.out.println("Smaller Hand Angle at " + hour + ":" + minute + " -> " + angle + " degrees");

        sc.close();
    }
}
