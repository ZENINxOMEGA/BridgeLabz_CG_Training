import java.util.Scanner;

public class UniversityEndingScore {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Subject 1 Marks: ");
        double m1 = sc.nextDouble();

        System.out.print("Enter Subject 2 Marks: ");
        double m2 = sc.nextDouble();

        System.out.print("Enter Subject 3 Marks: ");
        double m3 = sc.nextDouble();

        double percentage = (m1 + m2 + m3) / 3.0;
        double score = percentage / 10.0;

        String standing;

        if (m1 < 40 || m2 < 40 || m3 < 40) {
            standing = "Fail";
        }
        else if (score >= 8.5 && m1 >= 50 && m2 >= 50 && m3 >= 50) {
            standing = "First Division with Distinction";
        }
        else if (score >= 6.0) {
            standing = "First Division";
        }
        else if (score >= 4.0) {
            standing = "Pass";
        }
        else {
            standing = "Fail";
        }

        System.out.println("Percentage: " + percentage + "%");
        System.out.println("Score: " + score + "/10");
        System.out.println("Standing: " + standing);

        sc.close();
    }
}