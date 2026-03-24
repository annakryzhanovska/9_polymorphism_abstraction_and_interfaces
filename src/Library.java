import books.Book;
import books.EBook; // Needed for downcasting/instanceof

public class Library {

    // This is a `books.Book` array with the capacity to store 10 books.
    private Book[] books = new Book[10];
    int bookCount = 0;

    public void addBook(Book book) {
        if (bookCount < 10) {
            books[bookCount] = book;
            bookCount++;
        } else {
            System.out.println("The library is full. Cannot add more books.");
        }
    }


    public void printBookDetails() {
        if (bookCount == 0) {
            System.out.println("The library is empty.");
        }else {
            System.out.println("Current books in the library:");
            for (int i = 0; i < bookCount; i++) {
                Book currentBook = books[i];
                //TODO: Explain which toString() method is called at runtime.
//Es wird nicht unbedingt die Methode der Klasse Book aufgerufen, sondern die Methode der Klasse, von der das Objekt ursprünglich erstellt wurde
//Zur Laufzeit (at runtime) schaut Java in das Array und sieht ein Objekt(-> seinen Bauplan, ZB new AudioBook()), dann sucht Java zuerst in der Klasse
//Klasse AudioBook nach der toString()-Methode. Nur wenn AudioBook keine eigene toString()-Methode hat, geht Java eine Stufe höher zur Superklasse Book und nimmt die dortige Methode Polymorphie
                System.out.println(currentBook.toString());
            }
        }
    }


    /**
     * TODO:
     *  This is an overloaded version of 'printBookDetails()'
     *  The compiler selects this version because of the 'boolean' parameter
     */
    public void printBookDetails(boolean includeFormat) {
        if (bookCount == 0) {
            System.out.println("The library is empty.");
        } else {
            System.out.println("Current books in the library (Format included: " + includeFormat + "):");
            for (int i = 0; i < bookCount; i++) {
                Book currentBook = books[i];
                //TODO add an if statement depending on the includeFormat parameter.
                //  if it is false, use the toString() method
                //  if it is true, add the format to the output
                if(includeFormat){
                    System.out.println(currentBook.toString() + " [Format: " + currentBook.getFormat() + " ]");
                } else{
                    System.out.println(currentBook.toString());
                }
            }
        }
    }

    /**
     * TODO
     *  1. Implement this method to print specific details (like file size) ONLY for EBooks.
     *  2. Use the 'instanceof' operator to check if the currentBook is an EBook
     *  3. If it is, 'Downcast' the Book reference to an EBook reference to call
     *  the subclass-specific 'getFileSizeMB()' method
     *  4. Print title and file size
     */
    public void printEbookDetails() {
        System.out.println("\n--- EBook Specific Details ---");
        for (int i = 0; i < bookCount; i++) {
            Book currentBook = books[i];
            if (currentBook instanceof EBook){
                // 3. Downcasting: Den allgemeinen Book-Typ in den speziellen EBook-Typ umwandeln
                EBook eBook = (EBook) currentBook;
                // 4. Titel (von Book geerbt) und Dateigröße (spezifisch für EBook) ausgeben
                System.out.println("Title: " + eBook.getTitle() + " Format: " + eBook.getFormat());
            }



        }
        System.out.println("-------------------------------------------");
    }
}