package library.transactions;

import library.books.Book;
import library.members.Student;
import library.members.Faculty;

public class Issue {
    private String[] issuedBooks;
    private int count; // Number of issued books
    private final int MAX_ISSUED = 100; // Maximum capacity

    public Issue() {
        issuedBooks = new String[MAX_ISSUED];
        count = 0;
    }

    // Issue book to a Student
    public void issueBook(Book book, Student student) {
        if (count < MAX_ISSUED) {
            String record = "Book: " + book.getTitle() + " issued to Student: " + student.getName();
            issuedBooks[count++] = record;
            System.out.println(record);
        } else {
            System.out.println("Cannot issue more books. Limit reached!");
        }
    }

    // Issue book to a Faculty
    public void issueBook(Book book, Faculty faculty) {
        if (count < MAX_ISSUED) {
            String record = "Book: " + book.getTitle() + " issued to Faculty: " + faculty.getName();
            issuedBooks[count++] = record;
            System.out.println(record);
        } else {
            System.out.println("Cannot issue more books. Limit reached!");
        }
    }

    // Display all issued books
    public void displayIssuedBooks() {
        System.out.println("\nAll Issued Books:");
        for (int i = 0; i < count; i++) {
            System.out.println(issuedBooks[i]);
        }
    }
}
