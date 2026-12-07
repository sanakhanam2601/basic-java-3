
class Book {

    // Private variables (Encapsulation)
    private int bookId;
    private String bookName;
    private String author;
    private boolean issued;

    // Constructor
    Book(int bookId, String bookName, String author) {

        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.issued = false;
    }

    // Display book details
    void displayDetails() {

        System.out.println("\nBook ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Author: " + author);

        if (issued) {
            System.out.println("Status: Issued");
        }
        else {
            System.out.println("Status: Available");
        }
    }

    // Issue book
    void issueBook() {

        if (!issued) {

            issued = true;
            System.out.println("Book issued successfully!");

        }
        else {
            System.out.println("Book is already issued!");
        }
    }

    // Return book
    void returnBook() {

        if (issued) {

            issued = false;
            System.out.println("Book returned successfully!");

        }
        else {
            System.out.println("Book was not issued!");
        }
    }
}

public class LibraryManagement {

    public static void main(String[] args) {

        Book b1 = new Book(101, "Java Programming",
                           "James Gosling");

        b1.displayDetails();

        b1.issueBook();

        b1.displayDetails();

        b1.returnBook();

        b1.displayDetails();
    }
}
