package librarysystem;

import java.util.ArrayList;

public class LibraraySystem {

    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<Member> members = new ArrayList<>();
    private ArrayList<BorrowRecord> records = new ArrayList<>();

    // Constructor
    public LibrarySystem() {
        books.add(new Book(101, "Java Basics", "Ali"));
        books.add(new Book(102, "OOP Concepts", "Sara"));
        books.add(new Book(103, "Data Structures", "Omar"));
    }

    public void addBook(Book b) {
        books.add(b);
        System.out.println("Book added.");
    }

    public void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No books found.");
        } else {
            for (Book b : books) {
                b.display();
            }
        }
    }

    public Book searchById(int id) {
        for (Book b : books) {
            if (b.getBookId() == id)
                return b;
        }
        return null;
    }

    public void searchByTitle(String title) {
        boolean found = false;
        for (Book b : books) {
            if (b.getTitle().toLowerCase().contains(title.toLowerCase())) {
                b.display();
                found = true;
            }
        }
        if (!found) System.out.println("No books found.");
    }

    public void searchByAuthor(String author) {
        boolean found = false;
        for (Book b : books) {
            if (b.getAuthor().equalsIgnoreCase(author)) {
                b.display();
                found = true;
            }
        }
        if (!found) System.out.println("No books found.");
    }

    public void deleteBook(int id) {
        Book b = searchById(id);
        if (b != null) {
            books.remove(b);
            System.out.println("Book deleted.");
        } else {
            System.out.println("Book not found.");
        }
    }

    public void updateBook(int id, String newTitle, String newAuthor) {
        Book b = searchById(id);
        if (b != null) {
            b.setTitle(newTitle);
            b.setAuthor(newAuthor);
            System.out.println("Book updated successfully.");
        } else {
            System.out.println("Book not found.");
        }
    }

    public void addMember(Member m) {
        members.add(m);
        System.out.println("Member added.");
    }

    public void viewMembers() {
        if (members.isEmpty()) {
            System.out.println("No members found.");
        } else {
            for (Member m : members) {
                m.display();
            }
        }
    }

    public void borrowBook(int bookId, int memberId) {
        Book b = searchById(bookId);
        if (b != null && b.isAvailable()) {
            records.add(new BorrowRecord(records.size() + 1, bookId, memberId));
            b.setAvailable(false);
            System.out.println("Book borrowed.");
        } else {
            System.out.println("Book not available.");
        }
    }

    public void returnBook(int bookId) {
        for (BorrowRecord r : records) {
            if (r.getBookId() == bookId && !r.isReturned()) {
                r.returnBook();
                Book b = searchById(bookId);
                if (b != null) b.setAvailable(true);
                System.out.println("Book returned.");
                return;
            }
        }
        System.out.println("Record not found.");
    }
}