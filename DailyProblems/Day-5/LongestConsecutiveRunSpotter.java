
/*
 * Number Line Longest Consecutive Run Spotter
 *
 * Given an unsorted array, find the length of
 * the longest consecutive integer sequence.
 *
 * Conditions:
 * 1. Sort the array in ascending order.
 * 2. Count consecutive elements.
 * 3. Ignore duplicate elements.
 * 4. Print the longest consecutive run length.
 *
 * Sample Input:
 * Badge Numbers: [100, 4, 200, 1, 3, 2]
 *
 * Sample Output:
 * Longest Consecutive Run Length: 4
 */

import java.util.Scanner;
import java.util.Arrays;

public class LongestConsecutiveRunSpotter {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Longest Consecutive Run Length: 0");
            sc.close();
            return;
        }

        int[] arr = new int[n];

        System.out.println("Enter the badge numbers:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        Arrays.sort(arr);

        int count = 1;
        int maxCount = 1;

        for (int i = 1; i < n; i++) {

            if (arr[i] == arr[i-1]) {
                continue;
            } else if (arr[i] == arr[i-1] + 1) {
                count++;
            } else {
                count = 1;
            }

            if (count > maxCount) {
                maxCount = count;
            }
        }

        System.out.println("Longest Consecutive Run Length: " + maxCount);

        sc.close();
    }
}
