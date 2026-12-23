
/*
 * Grid Row-Zero Cleaner (Without Chain Reaction)
 *
 * Given a 3x3 matrix, if any element is zero,
 * convert its entire row and column to zero.
 *
 * Conditions:
 * 1. Record the rows and columns containing
 *    original zeros before modifying the matrix.
 * 2. Update the matrix in a second pass.
 * 3. Print the updated matrix.
 *
 * Sample Input:
 * 1 1 1
 * 1 0 1
 * 1 1 1
 *
 * Sample Output:
 * [1, 0, 1]
 * [0, 0, 0]
 * [1, 0, 1]
 */

import java.util.Scanner;
import java.util.Arrays;

public class GridRowZeroCleaner {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] arr = new int[3][3];

        System.out.println("Enter the elements of 3x3 matrix:");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        int[] row = new int[3];
        int[] col = new int[3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                if (arr[i][j] == 0) {
                    row[i] = 1;
                    col[j] = 1;
                }
            }
        }

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                if (row[i] == 1 || col[j] == 1) {
                    arr[i][j] = 0;
                }
            }
        }

        System.out.println("Updated Matrix:");

        for (int i = 0; i < 3; i++) {
            System.out.println(Arrays.toString(arr[i]));
        }

        sc.close();
    }
}
