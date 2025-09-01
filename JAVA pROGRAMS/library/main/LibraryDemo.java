package library.main;

import library.books.Book;
import library.books.ReferenceBook;
import library.books.TextBook;
import library.members.Student;
import library.members.Faculty;
import library.transactions.Issue;

public class LibraryDemo {
    public static void main(String[] args) {
        // Create books
        Book b1 = new ReferenceBook("Encyclopedia", "John Smith", "ISBN101");
        Book b2 = new TextBook("Java Programming", "James Gosling", "ISBN102");

        // Create members
        Student s1 = new Student("Alice", "S001");
        Faculty f1 = new Faculty("Dr. Brown", "F001");

        // Issue books
        Issue issue = new Issue();
        issue.issueBook(b1, s1);
        issue.issueBook(b2, f1);

        // Display all issued books
        issue.displayIssuedBooks();
    }
}
