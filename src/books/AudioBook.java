package books;

public class AudioBook extends Book{


    private final int durationMinutes;

     public AudioBook(String title, String author, int durationMinutes) {
     super(title, author);
     this.durationMinutes = durationMinutes;
    }


    public int getDurationMinutes() {
        return this.durationMinutes;
    }


    @Override
    public String toString() {
        return "AudioBook: " + this.title + ", Author: " + this.author + ", Size: " + this.durationMinutes + " minutes";
    }

    @Override
    public String getFormat(){
         return "Audio";
    }
}
