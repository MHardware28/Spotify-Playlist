import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class JazzPlaylist implements Playlist{
    private String name;
    private List<Song> songs;

    public JazzPlaylist(String name) {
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
        if ("Jazz".equalsIgnoreCase(song.getGenre())) {
            songs.add(song);
            System.out.println("Added '" + song.getTitle() + "' to " + name + ".");
        } else {
            System.out.println("Error: '" + song.getTitle() + "' is not a Jazz song. Cannot be added.");
        }
    }

    @Override
    public void removeSong(Song song) {
        if (songs.remove(song)) {
            System.out.println("Removed '" + song.getTitle() + "' from " + name + ".");
        } else {
            System.out.println("Error: '" + song.getTitle() + "' not found in " + name + ".");
        }
    }

    @Override
    public void playAllSongs() {
        System.out.println("Now playing all songs in '" + name + "':");
        for (Song song : songs) {
            System.out.println("  - Playing: " + song);
        }
    }
}
