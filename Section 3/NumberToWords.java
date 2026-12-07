
import java.util.Scanner;

public class NumberToWords {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] ones = {
            "Zero", "One", "Two", "Three", "Four",
            "Five", "Six", "Seven", "Eight", "Nine"
        };

        String[] teens = {
            "Ten", "Eleven", "Twelve", "Thirteen",
            "Fourteen", "Fifteen", "Sixteen",
            "Seventeen", "Eighteen", "Nineteen"
        };

        String[] tens = {
            "", "", "Twenty", "Thirty", "Forty",
            "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"
        };

        System.out.print("Enter a three-digit number: ");
        int num = sc.nextInt();

        if (num < 100 || num > 999) {
            System.out.println("Enter a valid three-digit number");
        }
        else {
            int h = num / 100;
            int r = num % 100;

            System.out.print(ones[h] + " Hundred ");

            if (r >= 10 && r <= 19) {
                System.out.print(teens[r - 10]);
            }
            else {
                System.out.print(tens[r / 10] + " ");
                System.out.print(ones[r % 10]);
            }
        }

        sc.close();
    }
}
