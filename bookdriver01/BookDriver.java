
package labprograms.bookdriver01;

class Book{

    int bookID;
    String bookName;
    String author;
    double price;

    Book(){
        bookID = 101;
        bookName = "Unknown";
        author = "Unknown";
        price = 0.0;
    }

    Book(int bookID, String bookName, String author, double price){
        this.bookID = bookID;
        this.bookName = bookName;
        this.author = author;
        this.price = price;
    }

    Book(int bookID, String bookName){
        this.bookID = bookID;
        this.bookName = bookName;
        this.author = "Not Assigned";
        this.price = 0.0;
    }

    Book(int bookID, String bookName, String author){
        this.bookID = bookID;
        this.bookName = bookName;
        this.author = author;
        this.price = 0.0;
    }

    void display(){
        System.out.println("Book ID   : "+bookID);
        System.out.println("Book Name : "+bookName);
        System.out.println("Author    : "+author);
        System.out.println("Price     : "+price);
        System.out.println("-------------------------");
    }
}
public class BookDriver {
    public static void main(String[] args) {

        Book b1 = new Book();
        Book b2 = new Book(102,"Java Programming","James Gosling",650.50);
        Book b3 = new Book(103,"Python Programming");
        Book b4 = new Book(104,"Effective Java","Joshua Bloch");

        b1.display();
        b2.display();
        b3.display();
        b4.display();
    }
}