import java.util.Scanner;

public class DailyProfitUnbrokenStreak {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of days: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid number of days");
            sc.close();
            return;
        }

        int[] arr = new int[n];

        System.out.println("Enter the daily profit/loss:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int currentSum = arr[0];
        int maxSum = arr[0];

        for (int i = 1; i < n; i++) {

            if (arr[i] > currentSum + arr[i]) {
                currentSum = arr[i];
            } else {
                currentSum = currentSum + arr[i];
            }

            if (currentSum > maxSum) {
                maxSum = currentSum;
            }
        }

        System.out.println("Best Unbroken Streak Total: " + maxSum);

        sc.close();
    }
}
