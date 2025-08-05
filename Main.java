public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        Book1 b1 = new Book1(101, "Basics of Python", "Krish");
        Book1 b2 = new Book1(102, "Ramayana", "Valmiki");

        library.addBook(b1);
        library.addBook(b2);

        library.showBooks();

        library.issueBook(b1);
        library.showBooks();

        library.returnBook(b1);
        library.showBooks();
    }
}
