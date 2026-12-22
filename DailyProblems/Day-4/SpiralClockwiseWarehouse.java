import java.util.Scanner;
import java.util.ArrayList;

public class SpiralClockwiseWarehouse {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] arr = new int[3][3];

        System.out.println("Enter the elements of 3x3 matrix:");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        int top = 0;
        int bottom = 2;
        int left = 0;
        int right = 2;

        ArrayList<Integer> result = new ArrayList<>();

        while (top <= bottom && left <= right) {

            for (int i = left; i <= right; i++) {
                result.add(arr[top][i]);
            }
            top++;

            for (int i = top; i <= bottom; i++) {
                result.add(arr[i][right]);
            }
            right--;

            if (top <= bottom) {
                for (int i = right; i >= left; i--) {
                    result.add(arr[bottom][i]);
                }
                bottom--;
            }

            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    result.add(arr[i][left]);
                }
                left++;
            }
        }

        System.out.println("Spiral Order: " + result);

        sc.close();
    }
}
