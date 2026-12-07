
import java.util.Scanner;

public class ArrayRotation {

    static void reverse(int[] arr, int start, int end) {

        while (start < end) {

            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid array size");
            return;
        }

        int[] arr = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter rotation count: ");
        int k = sc.nextInt();

        k = ((k % n) + n) % n;

        // Reverse entire array
        reverse(arr, 0, n - 1);

        // Reverse first n-k elements
        reverse(arr, 0, n - k - 1);

        // Reverse remaining elements
        reverse(arr, n - k, n - 1);

        System.out.println("Rotated Array:");

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        sc.close();
    }
}
