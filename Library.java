import java.util.*;

public class Library {
    private ArrayList<Book1> books = new ArrayList<>();

    public void addBook(Book1 book) {
        books.add(book);
        System.out.println("Book added successfully.");
    }

    public void showBooks() {
        for (Book1 book : books) {
            System.out.println(book.getBookId() + " - " + book.getTitle() + " by " + book.getAuthor() + " | Issued: " + book.isIssued());
        }
    }

    public void issueBook(Book1 book) {
        for (Book1 b : books) {
            if (b.getBookId() == book.getBookId()) {
                if (!b.isIssued()) {
                    b.setIssued(true);
                    System.out.println("Book issued successfully.");
                    return;
                } else {
                    System.out.println("Book is already issued.");
                    return;
                }
            }
        }
        System.out.println("Book not found.");
    }

    public void returnBook(Book1 book) {
        for (Book1 b : books) {
            if (b.getBookId() == book.getBookId()) {
                if (b.isIssued()) {
                    b.setIssued(false);
                    System.out.println("Book returned successfully.");
                    return;
                } else {
                    System.out.println("Book was not issued.");
                    return;
                }
            }
        }
        System.out.println("Book not found.");
    }
}
