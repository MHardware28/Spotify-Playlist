import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class User {
    private String username;
    private List<Playlist> playlists;

    public User(String username) {
        this.username = username;
        this.playlists = new ArrayList<>();
    }

    public Playlist createPlaylist(String name, String type) {
        Playlist newPlaylist = null;
        switch (type) {
            case "Pop": newPlaylist = new PopPlaylist(name);
            break;
            case "Rock": newPlaylist = new RockPlaylist(name);
            break;
            case "Jazz": newPlaylist = new JazzPlaylist(name);
            break;
            default: System.out.println("Invalid playlist type. Choose Pop, Rock, or Jazz."); return null;
        }
        playlists.add(newPlaylist);
        System.out.println("Created a new " + type + " playlist called '" + name + "'.");
        return newPlaylist;
    }

    public void deletePlaylist(Playlist playlist) {
        if (playlists.remove(playlist)) {
            System.out.println("Deleted playlist '" + playlist.getName() + "'.");
        } else {
            System.out.println("Error: Playlist '" + playlist.getName() + "' not found.");
        }
    }

    public void addSongToPlaylist(Playlist playlist, Song song) {
        playlist.addSong(song);
    }

    public void removeSongFromPlaylist(Playlist playlist, Song song) {
        playlist.removeSong(song);
    }
}
