import java.util.Scanner;

public class SaddlePointLookoutSpotter {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] arr = new int[3][3];

        System.out.println("Enter the elements of 3x3 matrix:");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        boolean found = false;

        for (int i = 0; i < 3; i++) {

            int min = arr[i][0];
            int col = 0;

            for (int j = 1; j < 3; j++) {
                if (arr[i][j] < min) {
                    min = arr[i][j];
                    col = j;
                }
            }

            int max = arr[0][col];

            for (int k = 1; k < 3; k++) {
                if (arr[k][col] > max) {
                    max = arr[k][col];
                }
            }

            int count = 0;

            for (int j = 0; j < 3; j++) {
                if (arr[i][j] == min) {
                    count++;
                }
            }

            if (min == max && count == 1) {
                System.out.println("Saddle Point: " + min
                        + " at (Row " + (i + 1)
                        + ", Col " + (col + 1) + ")");

                found = true;
            }
        }

        if (!found) {
            System.out.println("No Saddle Point Found");
        }

        sc.close();
    }
}
