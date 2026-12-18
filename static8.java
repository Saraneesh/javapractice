public class Q8_LibraryManagementSystem {
    static int totalBooks = 0;

    static {
        System.out.println("Library book management system is ready.");
    }

    String isbn;
    String title;
    String author;

    Q8_LibraryManagementSystem(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        totalBooks++;
    }

    void display() {
        System.out.println("ISBN: " + isbn + ", Title: " + title + ", Author: " + author);
    }

    static void displayTotalBooks() {
        System.out.println("Total books: " + totalBooks);
    }

    public static void main(String[] args) {
        Q8_LibraryManagementSystem b1 =
                new Q8_LibraryManagementSystem("978-001", "Java Basics", "Kumar");
        Q8_LibraryManagementSystem b2 =
                new Q8_LibraryManagementSystem("978-002", "DSA in Java", "Ravi");
        Q8_LibraryManagementSystem b3 =
                new Q8_LibraryManagementSystem("978-003", "OOP Concepts", "Meena");

        b1.display();
        b2.display();
        b3.display();
        displayTotalBooks();
    }
}
