import java.io.*;
import java.util.*;

class Book implements Serializable {
    String title;
    String author;

    Book(String title, String author) {
        this.title = title;
        this.author = author;
    }
}

public class LibrarySystem {

    static final String FILE_NAME = "books.dat";

    // Load books from file
    public static ArrayList<Book> loadBooks() {
        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) return new ArrayList<>();

            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file));
            ArrayList<Book> books = (ArrayList<Book>) ois.readObject();
            ois.close();
            return books;

        } catch (Exception e) {
            System.out.println("Error loading file. Starting fresh library.");
            return new ArrayList<>();
        }
    }

    // Save books to file
    public static void saveBooks(ArrayList<Book> books) {
        try {
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME));
            oos.writeObject(books);
            oos.close();
        } catch (Exception e) {
            System.out.println("Error saving file.");
        }
    }

    // Add book
    public static void addBook(ArrayList<Book> books, Scanner sc) {
        System.out.print("Enter book title: ");
        String title = sc.nextLine().trim();

        System.out.print("Enter author name: ");
        String author = sc.nextLine().trim();

        if (title.isEmpty() || author.isEmpty()) {
            System.out.println("Error: Title and author cannot be empty.");
            return;
        }

        books.add(new Book(title, author));
        saveBooks(books);
        System.out.println("Book added successfully!");
    }

    // Remove book
    public static void removeBook(ArrayList<Book> books, Scanner sc) {
        System.out.print("Enter book title to remove: ");
        String title = sc.nextLine().trim();

        if (title.isEmpty()) {
            System.out.println("Error: Title cannot be empty.");
            return;
        }

        boolean found = false;

        Iterator<Book> it = books.iterator();
        while (it.hasNext()) {
            Book b = it.next();
            if (b.title.equalsIgnoreCase(title)) {
                it.remove();
                found = true;
                break;
            }
        }

        if (found) {
            saveBooks(books);
            System.out.println("Book removed successfully!");
        } else {
            System.out.println("Book not found.");
        }
    }

    // Search book
    public static void searchBook(ArrayList<Book> books, Scanner sc) {
        System.out.print("Enter keyword to search: ");
        String keyword = sc.nextLine().toLowerCase().trim();

        if (keyword.isEmpty()) {
            System.out.println("Error: Keyword cannot be empty.");
            return;
        }

        boolean found = false;

        System.out.println("\nSearch Results:");
        for (Book b : books) {
            if (b.title.toLowerCase().contains(keyword) ||
                b.author.toLowerCase().contains(keyword)) {

                System.out.println("- " + b.title + " by " + b.author);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching books found.");
        }
    }

    // Display menu
    public static void menu() {
        System.out.println("\n===== LIBRARY SYSTEM =====");
        System.out.println("1. Add Book");
        System.out.println("2. Remove Book");
        System.out.println("3. Search Book");
        System.out.println("4. Exit");
        System.out.print("Enter choice: ");
    }

    // Main method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Book> books = loadBooks();

        while (true) {
            menu();

            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    addBook(books, sc);
                    break;

                case "2":
                    removeBook(books, sc);
                    break;

                case "3":
                    searchBook(books, sc);
                    break;

                case "4":
                    System.out.println("Exiting... Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Please enter 1-4.");
            }
        }
    }
}