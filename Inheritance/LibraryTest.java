import java.util.ArrayList;

class LibraryItem {
    int id;
    String title;
    int year;

    // Count total objects created
    static int totalItems = 0;

    // Default constructor
    LibraryItem() {
        id = 0;
        title = "Not Assigned";
        year = 0;
        totalItems++;

        System.out.println("Library Item Created");
    }

    // Parameterized constructor
    LibraryItem(int id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;
        totalItems++;

        System.out.println("Library Item Created");
    }

    // Copy constructor
    LibraryItem(LibraryItem item) {
        this.id = item.id;
        this.title = item.title;
        this.year = item.year;
        totalItems++;

        System.out.println("Library Item Copied");
    }

    double calculateLateFee(int days) {
        return 0;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Year: " + year);
    }
}

// Book class
class Book extends LibraryItem {
    String author;
    int pages;

    // Default constructor
    Book() {
        super();
        author = "Not Assigned";
        pages = 0;
    }

    // Parameterized constructor
    Book(int id, String title, int year,
         String author, int pages) {

        super(id, title, year);

        this.author = author;
        this.pages = pages;
    }

    // Copy constructor
    Book(Book b) {
        super(b);

        this.author = b.author;
        this.pages = b.pages;
    }

    // Late fee: Rs. 2 per day
    double calculateLateFee(int days) {
        return days * 2;
    }

    void display() {
        super.display();

        System.out.println("Author: " + author);
        System.out.println("Pages: " + pages);
    }
}

// ReferenceBook class
class ReferenceBook extends Book {
    int edition;
    boolean isRestricted;

    ReferenceBook(int id, String title, int year,
                  String author, int pages,
                  int edition, boolean isRestricted) {

        super(id, title, year, author, pages);

        this.edition = edition;
        this.isRestricted = isRestricted;
    }

    // Copy constructor
    ReferenceBook(ReferenceBook r) {
        super(r);

        this.edition = r.edition;
        this.isRestricted = r.isRestricted;
    }

    // Reference books cannot be borrowed
    double calculateLateFee(int days) {
        return -1;
    }

    void display() {
        super.display();

        System.out.println("Edition: " + edition);
        System.out.println("Restricted: " + isRestricted);
    }
}

// Magazine class
class Magazine extends LibraryItem {
    int issueNumber;
    String publisher;

    // Default constructor
    Magazine() {
        super();
        issueNumber = 0;
        publisher = "Not Assigned";
    }

    // Parameterized constructor
    Magazine(int id, String title, int year,
             int issueNumber, String publisher) {

        super(id, title, year);

        this.issueNumber = issueNumber;
        this.publisher = publisher;
    }

    // Copy constructor
    Magazine(Magazine m) {
        super(m);

        this.issueNumber = m.issueNumber;
        this.publisher = m.publisher;
    }

    // Late fee: Rs. 1 per day
    double calculateLateFee(int days) {
        return days * 1;
    }

    void display() {
        super.display();

        System.out.println("Issue Number: " + issueNumber);
        System.out.println("Publisher: " + publisher);
    }
}

// Main class
public class LibraryTest {
    public static void main(String[] args) {

        ArrayList<LibraryItem> items = new ArrayList<>();

        // Full details Book
        Book b1 = new Book(
            101, "Java Programming", 2024,
            "James Gosling", 500
        );

        // Placeholder Book
        Book b2 = new Book();

        // Reference Book
        ReferenceBook r1 = new ReferenceBook(
            102, "Data Structures", 2023,
            "Mark Allen", 600, 2, true
        );

        // Magazine
        Magazine m1 = new Magazine(
            103, "Technology Today", 2025,
            15, "Tech Publications"
        );

        // Duplicate Book
        Book b3 = new Book(b1);

        // Add all items to mixed list
        items.add(b1);
        items.add(b2);
        items.add(r1);
        items.add(m1);
        items.add(b3);

        int delayDays = 5;

        System.out.println("\nLIBRARY MANAGEMENT REPORT");
        System.out.println("----------------------------");

        for (LibraryItem item : items) {

            item.display();

            double fee = item.calculateLateFee(delayDays);

            if (fee == -1) {
                System.out.println("Late Fee: Not Applicable");
                System.out.println("Reason: Reference books cannot be borrowed.");
            } else {
                System.out.println("Late Fee: Rs. " + fee);
            }

            System.out.println("----------------------------");
        }

        // Display total objects created
        System.out.println("Total Library Items Created: "
                           + LibraryItem.totalItems);
    }
}