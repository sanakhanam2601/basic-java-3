
import java.util.Scanner;

public class StrongNumberRange {

    static int factorial(int n) {
        int fact = 1;

        for (int i = 1; i <= n; i++) {
            fact *= i;
        }

        return fact;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter starting number: ");
        int start = sc.nextInt();

        System.out.print("Enter ending number: ");
        int end = sc.nextInt();

        if (start < 0 || end < start) {
            System.out.println("Invalid range");
        }
        else {
            System.out.println("Strong Numbers:");

            for (int num = start; num <= end; num++) {

                int temp = num;
                int sum = 0;

                do {
                    int digit = temp % 10;
                    sum += factorial(digit);
                    temp /= 10;
                } while (temp > 0);

                if (sum == num) {
                    System.out.println(num);
                }
            }
        }

        sc.close();
    }
}
