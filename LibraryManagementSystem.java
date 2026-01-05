import java.util.ArrayList;
import java.util.Scanner;

// Book class
class Book {
    private String title;
    private String author;
    private String isbn;

    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getIsbn() { return isbn; }

    @Override
    public String toString() {
        return "Title: " + title + ", Author: " + author + ", ISBN: " + isbn;
    }
}

// Library class
class Library {
    private ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        for (Book b : books) {
            if (b.getIsbn().equals(book.getIsbn())) {
                System.out.println("Book with this ISBN already exists!");
                return;
            }
        }
        books.add(book);
        System.out.println("Book added successfully!");
    }

    public void removeBook(String isbn) {
        for (Book b : books) {
            if (b.getIsbn().equals(isbn)) {
                books.remove(b);
                System.out.println("Book removed successfully!");
                return;
            }
        }
        System.out.println("Book not found!");
    }

    public void searchBook(String title) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                System.out.println("Found: " + b);
                return;
            }
        }
        System.out.println("Book not found!");
    }

    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
        } else {
            for (Book b : books) {
                System.out.println(b);
            }
        }
    }
}

// Main class
public class LibraryManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        while (true) {
    System.out.println("\n--- Library Menu ---");
    System.out.println("1. Add Book");
    System.out.println("2. Remove Book");
    System.out.println("3. Search Book");
    System.out.println("4. Display All Books");
    System.out.println("5. Exit");
    System.out.print("Enter choice: ");

    int choice = sc.nextInt();
    sc.nextLine(); // consume newline

    switch (choice) {
        case 1:
            System.out.print("Enter title: ");
            String title = sc.nextLine();
            System.out.print("Enter author: ");
            String author = sc.nextLine();
            System.out.print("Enter ISBN: ");
            String isbn = sc.nextLine();
            library.addBook(new Book(title, author, isbn));
            break;

        case 2:
            System.out.print("Enter ISBN to remove: ");
            String removeIsbn = sc.nextLine();
            library.removeBook(removeIsbn);
            break;

        case 3:
            System.out.print("Enter title to search: ");
            String searchTitle = sc.nextLine();
            library.searchBook(searchTitle);
            break;

        case 4:
            library.displayBooks();
            break;

        case 5:
            System.out.println("Exiting...");
            sc.close();
            return;

        default:
            System.out.println("Invalid choice! Try again.");
    }
      }
    }
}