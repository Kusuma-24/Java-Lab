import java.util.Scanner;

class Book {
    int bookId;
    String title, author;
    double price;

    static int count = 0;

    // Constructor
    Book(int bookId, String title, String author, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;

        count++;
    }

    // Display book details
    void display() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
    }

    // Search by Book ID
    void search(int id) {
        if (bookId == id) {
            System.out.println("Book Found!");
            display();
        }
    }

    // Search by Title
    void search(String t) {
        if (title.equalsIgnoreCase(t)) {
            System.out.println("Book Found!");
            display();
        }
    }

    // Find costlier book
    Book costlier(Book b) {
        if (this.price > b.price) {
            return this;
        } else {
            return b;
        }
    }

    // Display total books
    static void totalBooks() {
        System.out.println("Total Books: " + count);
    }
}

public class lab2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Book b1 = new Book(101, "Java", "James", 500);
        Book b2 = new Book(102, "Python", "Guido", 700);
        Book b3 = new Book(103, "C Programming", "Dennis", 400);

        System.out.println("Book Details:");

        b1.display();
        System.out.println();

        b2.display();
        System.out.println();

        b3.display();

        // Search by ID
        System.out.print("\nEnter Book ID to search: ");
        int id = sc.nextInt();

        b1.search(id);
        b2.search(id);
        b3.search(id);

        // Search by Title
        sc.nextLine();

        System.out.print("\nEnter Book Title to search: ");
        String title = sc.nextLine();

        b1.search(title);
        b2.search(title);
        b3.search(title);

        // Find costlier book
        Book costly = b1.costlier(b2);

        System.out.println("\nCostlier Book:");
        costly.display();

        // Total number of books
        Book.totalBooks();

        sc.close();
    }
}

