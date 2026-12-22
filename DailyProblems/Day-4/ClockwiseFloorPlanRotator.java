import java.util.Scanner;
import java.util.Arrays;

public class ClockwiseFloorPlanRotator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] arr = new int[3][3];

        System.out.println("Enter the elements of 3x3 matrix:");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < 3; i++) {
            for (int j = i + 1; j < 3; j++) {

                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }

        for (int i = 0; i < 3; i++) {

            int left = 0;
            int right = 2;

            while (left < right) {

                int temp = arr[i][left];
                arr[i][left] = arr[i][right];
                arr[i][right] = temp;

                left++;
                right--;
            }
        }

        System.out.println("Rotated 90 Clockwise:");

        for (int i = 0; i < 3; i++) {
            System.out.println(Arrays.toString(arr[i]));
        }

        sc.close();
    }
}
