import java.util.*;

public class Library {
    private List<Book> books;
    private List<Member> members;

    private final String BOOK_FILE = "books.dat";
    private final String MEMBER_FILE = "members.dat";

    public Library() {
        books = FileHandler.loadData(BOOK_FILE);
        members = FileHandler.loadData(MEMBER_FILE);

        if (books == null) books = new ArrayList<>();
        if (members == null) members = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
        saveData();
        System.out.println("Book added successfully!");
    }

    public void addMember(Member member) {
        members.add(member);
        saveData();
        System.out.println("Member added successfully!");
    }

    public void issueBook(int bookId) {
        for (Book b : books) {
            if (b.getId() == bookId && !b.isIssued()) {
                b.setIssued(true);
                saveData();
                System.out.println("Book issued successfully!");
                return;
            }
        }
        System.out.println("Book not available or already issued.");
    }

    public void returnBook(int bookId) {
        for (Book b : books) {
            if (b.getId() == bookId && b.isIssued()) {
                b.setIssued(false);
                saveData();
                System.out.println("Book returned successfully!");
                return;
            }
        }
        System.out.println("Invalid book ID or book not issued.");
    }

    public void showAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }
        for (Book b : books) {
            System.out.println(b);
        }
    }

    private void saveData() {
        FileHandler.saveData(books, BOOK_FILE);
        FileHandler.saveData(members, MEMBER_FILE);
    }
}
