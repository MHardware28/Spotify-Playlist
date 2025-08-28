import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Song { // Class declaration
    private String title;
    private String artist;
    private String genre;
    private String mood;
    private double duration;

    public Song(String title, String artist, String genre, String mood, double duration) {
        this.title = title;
        this.artist = artist;
        this.genre = genre;
        this.mood = mood;
        this.duration = duration;
    }

    /**
     * These are the getters for all constructors listed above
     * @return
     */
    public String getTitle(){
        return title;
    }
    public String getArtist(){
        return artist;
    }
    public String getGenre(){
        return genre;
    }
    public String getMood(){
        return mood;
    }
    public double duration(){
        return duration;
    }
    public String toString() {
        return "'" + title + "' by " + artist + " (" + duration + " mins)";
    }
}


