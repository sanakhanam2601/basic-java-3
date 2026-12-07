
import java.util.Scanner;

public class RepeatedPattern {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        String s = String.valueOf(num);

        for (int i = 0; i < s.length(); i++) {

            int digit = s.charAt(i) - '0';

            for (int j = 1; j <= i + 1; j++) {
                System.out.print(digit);
            }

            System.out.print(" ");
        }

        sc.close();
    }
}
