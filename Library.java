import java.util.ArrayList;

public class Library {
    ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully");
    }

    public void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available");
            return;
        }

        for (Book b : books) {
            System.out.println(
                b.id + " | " + b.title + " | " + b.author + " | Issued: " + b.isIssued
            );
        }
    }

    public void issueBook(int id) {
        for (Book b : books) {
            if (b.id == id && b.isIssued == false) {
                b.isIssued = true;
                System.out.println("Book issued");
                return;
            }
        }
        System.out.println("Book not available");
    }

    public void returnBook(int id) {
        for (Book b : books) {
            if (b.id == id && b.isIssued == true) {
                b.isIssued = false;
                System.out.println("Book returned");
                return;
            }
        }
        System.out.println("Invalid book ID");
    }
}
