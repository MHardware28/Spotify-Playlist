import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

interface Playlist {
    String getName();
    List<Song> getSongs();
    void addSong(Song song);
    void removeSong(Song song);
    void playAllSongs();
}
