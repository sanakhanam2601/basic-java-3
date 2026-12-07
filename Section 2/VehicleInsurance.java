
import java.util.Scanner;

public class VehicleInsurance {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Bike");
        System.out.println("2. Car");
        System.out.println("3. Commercial Vehicle");

        System.out.print("Choose vehicle type: ");
        int choice = sc.nextInt();

        System.out.print("Enter vehicle age: ");
        int age = sc.nextInt();

        System.out.print("Enter engine capacity (CC): ");
        int cc = sc.nextInt();

        double premium = 0;

        if (age < 0 || cc <= 0) {
            System.out.println("Invalid vehicle details");
        }
        else {
            switch (choice) {
                case 1:
                    premium = 1500;
                    break;

                case 2:
                    premium = 5000;
                    break;

                case 3:
                    premium = 8000;
                    break;

                default:
                    System.out.println("Invalid vehicle type");
            }

            if (premium > 0) {

                if (age > 5) {
                    premium += premium * 0.20;
                }

                if (cc > 1500) {
                    premium += premium * 0.15;
                }

                System.out.println("Insurance Premium: Rs." + premium);
            }
        }

        sc.close();
    }
}
