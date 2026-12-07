package Taskw3;


class Book {

    private int bookId;
    private String bookName;
    private String author;
    private boolean available;

    Book(int bookId, String bookName, String author) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.available = true;
    }

    public int getBookId() {
        return bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    void displayBook() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Author: " + author);
        System.out.println("Availability: " +
                (available ? "Available" : "Issued"));
    }
}
class Member {

    private int memberId;
    private String memberName;

    Member(int memberId, String memberName) {
        this.memberId = memberId;
        this.memberName = memberName;
    }

    public String getMemberName() {
        return memberName;
    }

    void borrowBook(Book book) {

        if (book.isAvailable()) {
            book.setAvailable(false);
            System.out.println(memberName + " borrowed " +
                    book.getBookName());
        } else {
            System.out.println("Book is already issued!");
        }
    }

    void returnBook(Book book) {

        if (!book.isAvailable()) {
            book.setAvailable(true);
            System.out.println(memberName + " returned " +
                    book.getBookName());
        } else {
            System.out.println("Book is already available!");
        }
    }
}
class Library {

    void displayBookDetails(Book book) {
        System.out.println("\n--- Book Details ---");
        book.displayBook();
    }
}

public class LibraryManagementSystem {

    public static void main(String[] args) {

        Book book1 = new Book(101, "Java Programming", "James Gosling");
        Book book2 = new Book(102, "Python Basics", "Guido van Rossum");

        Member member1 = new Member(1, "Madhan");
        Member member2 = new Member(2, "Arun");

        Library library = new Library();

        library.displayBookDetails(book1);
        library.displayBookDetails(book2);

        System.out.println("\n--- Borrow Book ---");
        member1.borrowBook(book1);

        member2.borrowBook(book1);

        library.displayBookDetails(book1);

        System.out.println("\n--- Return Book ---");
        member1.returnBook(book1);

        member2.borrowBook(book1);

        library.displayBookDetails(book1);
    }
}

