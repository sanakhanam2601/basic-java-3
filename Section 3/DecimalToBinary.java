
import java.util.Scanner;

public class DecimalToBinary {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a positive number: ");
        int num = sc.nextInt();

        if (num <= 0) {
            System.out.println("Enter a positive number");
        }
        else {
            String binary = "";

            while (num > 0) {

                int remainder = num % 2;

                binary = remainder + binary;

                num = num / 2;
            }

            System.out.println("Binary: " + binary);
        }

        sc.close();
    }
}
