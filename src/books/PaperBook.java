package books;

/**
 * This class contains all details of a paper-book. It inherits from book
 *
 * TODO:
 *  1. implement the class. You can take the ebook class as an example
 *  2. Implement the abstract method 'getFormat()' inherited from Book to return "Book".
 *  3. In the toString method also include the amount of pages
 */
public class PaperBook extends Book{

    private int pages;

    public PaperBook(String title, String author, int pages) {
        super(title, author);
        this.pages = pages;
    }

    public PaperBook(String title, String author) {
        super(title, author);
    }


    @Override
    public String toString() {
        return "PaperBook: " + this.title + ", Author: " + this.author + " pages: " + pages ;
    }

    @Override
    public String getFormat(){
        return "Book";
    }



}
