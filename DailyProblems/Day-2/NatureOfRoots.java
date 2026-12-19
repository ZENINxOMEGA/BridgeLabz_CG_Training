import java.util.Scanner;

public class NatureOfRoots {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the value of a:" );
        double a = sc.nextDouble();
        
        System.out.print("Enter the value of b:" );
        double b = sc.nextDouble();
        
        System.out.print("Enter the value of c:" );
        double c = sc.nextDouble();

        double D = b * b - 4 * a * c;

        if (D > 0) {
            double root1 = (-b + Math.sqrt(D)) / (2 * a);
            double root2 = (-b - Math.sqrt(D)) / (2 * a);
            System.out.println("Roots are real and distinct.");
            System.out.println("Root 1: " + root1);
            System.out.println("Root 2: " + root2);
        } else if (D == 0) {
            double root = -b / (2 * a);
            System.out.println("Roots are real and equal.");
            System.out.println("Root: " + root);
        } else {
            System.out.println("Roots are complex and imaginary.");
        }

        sc.close();
    }
}