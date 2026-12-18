class Book {
    int bookID;
    String title;
    String author;
    double price;


    static int totalBooks = 0;


    Book(int id, String t, String a, double p) {
        bookID = id;
        title = t;
        author = a;
        price = p;

        totalBooks++;
    }


    void display() {
        System.out.println("Book ID: " + bookID);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: Rs. " + price);
        System.out.println("----------------------");
    }


    void search(int id) {
        if (bookID == id) {
            System.out.println("Book found by ID:");
            display();
        } else {
            System.out.println("Book ID not found.");
        }
    }


    void search(String t) {
        if (title.equalsIgnoreCase(t)) {
            System.out.println("Book found by Title:");
            display();
        } else {
            System.out.println("Book Title not found.");
        }
    }


    Book costlierBook(Book b) {
        if (this.price > b.price) {
            return this;
        } else {
            return b;
        }
    }
}


public class Main {
    public static void main(String[] args) {

        System.out.println("Dhruv Prakash - 1BM25CS114");


        Book b1 = new Book(101, "Java Programming",
        "James Gosling", 550);

        Book b2 = new Book(102, "Python Basics",
        "Guido van Rossum", 450);

        Book b3 = new Book(103, "Data Structures",
        "Mark Allen", 650);


        System.out.println("BOOK DETAILS");
        b1.display();
        b2.display();
        b3.display();


        System.out.println("SEARCH BY ID");
        b1.search(101);

        System.out.println("SEARCH BY TITLE");
        b2.search("Python Basics");


        System.out.println("COSTLIER BOOK");
        Book costly = b1.costlierBook(b3);
        costly.display();

        System.out.println("Total Books Created: "
        + Book.totalBooks);
    }
}
