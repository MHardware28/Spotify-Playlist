import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PopPlaylist implements Playlist{
    private String name;
    private List<Song> songs;

    public PopPlaylist(String name) {
        this.name = name;
        this.songs = new ArrayList<>();
    }

    public String getName() {
        return name;
    }
    public List<Song> getSongs() {
        return songs;
    }
    public void addSong(Song song) {
        if ("Pop".equalsIgnoreCase(song.getGenre())) {
            songs.add(song);
            System.out.println("Added '" + song.getTitle() + "' to " + name + ".");
        } else {
            System.out.println("Error: '" + song.getTitle() + "' is not a Pop song. Cannot be added.");
        }
    }
    public void removeSong(Song song) {
        if (songs.remove(song)) {
            System.out.println("Removed '" + song.getTitle() + "' from " + name + ".");
        } else {
            System.out.println("Error: '" + song.getTitle() + "' not found in " + name + ".");
        }
    }
    public void playAllSongs() {
        System.out.println("Now playing all songs in '" + name + "':");
        for (Song song : songs) {
            System.out.println("  - Playing: " + song);
        }
    }
}
