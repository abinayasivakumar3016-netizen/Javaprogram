class Book {

    String isbn;
    String title;
    String author;

    static int totalBooks = 0;

    // Static Block
    static {
        System.out.println("Library Management System is Ready!");
    }

    // Constructor
    Book(String isbn, String title, String author) {

        this.isbn = isbn;
        this.title = title;
        this.author = author;

        totalBooks++;
    }

    // Display Book Details
    void display() {

        System.out.println("ISBN: " + isbn);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println();
    }

    // Static Method
    static void displayTotalBooks() {

        System.out.println("Total Books: " + totalBooks);
    }
}

public class LibraryManagement {

    public static void main(String[] args) {

        Book b1 = new Book("101", "Java Programming", "James");
        Book b2 = new Book("102", "Python Basics", "Guido");
        Book b3 = new Book("103", "C Programming", "Dennis");
        Book b4 = new Book("104", "Data Structures", "Mark");

        System.out.println("\nBook Details\n");

        b1.display();
        b2.display();
        b3.display();
        b4.display();

        // Display Total Books
        Book.displayTotalBooks();
    }
}