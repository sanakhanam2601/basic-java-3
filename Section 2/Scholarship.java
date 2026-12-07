
import java.util.Scanner;

public class Scholarship {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter marks percentage: ");
        double marks = sc.nextDouble();

        System.out.print("Enter attendance percentage: ");
        double attendance = sc.nextDouble();

        System.out.print("Enter family income: ");
        double income = sc.nextDouble();

        if (marks < 0 || marks > 100 ||
            attendance < 0 || attendance > 100 ||
            income < 0) {

            System.out.println("Invalid input");
        }
        else if (marks >= 85 && attendance >= 90 &&
                 income <= 300000) {

            System.out.println("Eligible for Scholarship");
        }
        else {
            System.out.println("Not Eligible for Scholarship");
        }

        sc.close();
    }
}
