package books;

public class EBook extends Book{

    private final double fileSizeMB;

    public EBook(String title, String author, double fileSizeMB) {
        super(title, author);
        this.fileSizeMB = fileSizeMB;
    }

    public double getFileSizeMB() {
        return this.fileSizeMB;
    }



    @Override
    public String toString() {
        return "EBook: " + this.title + ", Author: " + this.author + ", Size: " + this.fileSizeMB + " MB";
    }

    @Override
    public String getFormat(){
        return "Digital";
    }

}
