
import java.util.Scanner;

public class StudentRank {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid number of students");
            return;
        }

        String[] names = new String[n];
        int[] marks = new int[n];
        int[] rank = new int[n];

        for (int i = 0; i < n; i++) {

            System.out.print("Enter student name: ");
            names[i] = sc.next();

            System.out.print("Enter marks: ");
            marks[i] = sc.nextInt();

            if (marks[i] < 0 || marks[i] > 100) {
                System.out.println("Invalid marks");
                return;
            }
        }

        // Calculate ranks
        for (int i = 0; i < n; i++) {

            rank[i] = 1;

            for (int j = 0; j < n; j++) {

                if (marks[j] > marks[i]) {
                    rank[i]++;
                }
            }
        }

        // Display all students
        System.out.println("\n----- STUDENT RANK LIST -----");

        for (int i = 0; i < n; i++) {
            System.out.println(names[i] + " - Marks: "
                    + marks[i] + " - Rank: " + rank[i]);
        }

        // Display top three
        System.out.println("\n----- TOP THREE STUDENTS -----");

        for (int r = 1; r <= 3 && r <= n; r++) {

            for (int i = 0; i < n; i++) {

                if (rank[i] == r) {
                    System.out.println("Rank " + r + ": "
                            + names[i] + " - " + marks[i]);
                }
            }
        }

        sc.close();
    }
}
