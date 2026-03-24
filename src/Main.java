import books.AudioBook;
import books.Book;
import books.EBook;
import books.PaperBook;

public class Main {

    public static void main(String[] args) {

        Library myLibrary = new Library();

        EBook book1 = new EBook("The Lord of the Rings", "J.R.R. Tolkien", 5.1);
        PaperBook book2 = new PaperBook("The Hitchhiker's Guide to the Galaxy", "Douglas Adams");
        PaperBook book3 = new PaperBook("Pride and Prejudice", "Jane Austen");

        myLibrary.addBook(book1);
        myLibrary.addBook(book2);
        myLibrary.addBook(book3);

        EBook ebook1 = new EBook("Dune", "Frank Herbert", 2.5);
        AudioBook audiobook1 = new AudioBook("The Martian", "Andy Weir", 860);

        myLibrary.addBook(ebook1);
        myLibrary.addBook(audiobook1);

        myLibrary.printBookDetails();

        //TODO: Call printBookDetails() and observe which toString() method is executed
        //  (Book, EBook, or AudioBook). This is Dynamic Dispatch, as the JVM decides the method at runtime
//Der Java-Compiler prüft nur: „Hat die Klasse Book eine toString-Methode?“ (Ja, jede Klasse in Java hat sie, da sie von Object erbt). Der Compiler gibt sein Okay.
//Die JVM (Java Virtual Machine) schaut sich das tatsächliche Objekt im Speicher an.
//Ist es ein EBook-Objekt? Dann wird die toString()-Methode von EBook ausgeführt.
//Ist es ein AudioBook-Objekt? Dann wird die von AudioBook ausgeführt.
//Ist es ein PaperBook, das toString() nicht überschrieben hat? Dann wird die Version der Superklasse Book genommen.

        //TODO: Call the overloaded printBookDetails(boolean) method twice: once with true, once with false.
        //  Observe how the compiler selects the correct method signature

        System.out.println(" ");
        myLibrary.printBookDetails(true);
        System.out.println(" ");
        myLibrary.printBookDetails(false);
        System.out.println(" ");

        //TODO: Call printEbookDetails() to see specific EBook details
        myLibrary.printEbookDetails();



        // TODO: Book is now an abstract class. What happens if you try to create 'new Book(...)'?
        //   Why did we need to modify EBook.java and AudioBook.java? (Hint: See the 'getFormat()' method)

        System.out.println("\nTotal number of books created: " + Book.getTotalBooks());
    }


}
