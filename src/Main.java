import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Catalog of all available songs
        List<Song> allSongs = new ArrayList<>();
        // Pop
        allSongs.add(new Song("Levitating", "Dua Lipa", "Pop", "happy", 3.23));
        allSongs.add(new Song("Blinding Lights", "The Weekend", "Pop", "sad", 3.20));
        allSongs.add(new Song("Shape of You", "Ed Sheeran", "Pop", "happy", 3.53));
        allSongs.add(new Song("Dance Monkey", "Tones and I", "Pop", "happy", 3.29));
        allSongs.add(new Song("Bad Guy", "Billie Eilish", "Pop", "sad", 3.14));
        // Rock
        allSongs.add(new Song("Bohemian Rhapsody", "Queen", "Rock", "happy", 5.55));
        allSongs.add(new Song("Stairway to Heaven", "Led Zeppelin", "Rock", "sad", 3.02));
        allSongs.add(new Song("Smells Like Teen Spirit", "Nirvana", "Rock", "happy", 5.01));
        allSongs.add(new Song("Sweet Child o' Mine", "Guns N' Roses", "Rock", "sad", 5.56));
        allSongs.add(new Song("Hotel California", "Eagles", "Rock", "sad", 6.30));
        // Jazz
        allSongs.add(new Song("Take Five", "Dave Brubeck", "Jazz", "happy", 5.24));
        allSongs.add(new Song("So What", "Miles Davis", "Jazz", "sad", 4.22));
        allSongs.add(new Song("What a Wonderful World", "Louis Armstrong", "Jazz", "happy", 2.21));
        allSongs.add(new Song("My Favorite Things", "John Coltrane", "Jazz", "happy", 13.41));
        allSongs.add(new Song("At Last", "Etta James", "Jazz", "sad", 3.00));

        System.out.println("Welcome to the Music Streaming System!");
        User user = new User("Makayla");

        // Song Recommendation Section
        System.out.println("\nHow would you like to get song recommendations?");
        System.out.print("Enter 'genre', 'mood', or 'all' to see all songs: ");
        String choice = scanner.nextLine().toLowerCase();

        switch (choice) {
            case "genre":
                System.out.print("Enter a genre (Pop, Rock, Jazz): ");
                String genreChoice = scanner.nextLine();
                System.out.println("\n--- Recommended Songs based on '" + genreChoice + "' ---");
                allSongs.stream()
                        .filter(song -> song.getGenre().equalsIgnoreCase(genreChoice))
                        .forEach(System.out::println);
                break;
            case "mood":
                System.out.print("Enter a mood (happy/sad): ");
                String moodChoice = scanner.nextLine();
                System.out.println("\n--- Recommended Songs based on '" + moodChoice + "' ---");
                allSongs.stream()
                        .filter(song -> song.getMood().equalsIgnoreCase(moodChoice))
                        .forEach(System.out::println);
                break;
            case "all":
                System.out.println("\n--- All Available Songs ---");
                allSongs.forEach(System.out::println);
                break;
            default:
                System.out.println("Invalid choice. Skipping recommendations.");
                break;
        }

        // Playlist Management Section
        System.out.println("\n--- Creating and Managing Playlists ---");
        Playlist popPlaylist = user.createPlaylist("Makayla's Pop Hits", "Pop");
        Playlist rockPlaylist = user.createPlaylist("Rock", "Rock");

        // Adding songs to playlists
        if (popPlaylist != null) {
            user.addSongToPlaylist(popPlaylist, allSongs.get(0)); // "Levitating"
            user.addSongToPlaylist(popPlaylist, allSongs.get(2)); // "Shape of You"
        }

        if (rockPlaylist != null) {
            user.addSongToPlaylist(rockPlaylist, allSongs.get(5)); // "Bohemian Rhapsody"
            user.addSongToPlaylist(rockPlaylist, allSongs.get(6)); // "Stairway to Heaven"
        }

        // Attempt to add a Rock song to a Pop playlist
        if (popPlaylist != null) {
            user.addSongToPlaylist(popPlaylist, allSongs.get(5));
        }

        System.out.println("\nSongs in '" + popPlaylist.getName() + "': " + popPlaylist.getSongs());
        popPlaylist.playAllSongs();

        // Remove a song
        if (popPlaylist != null) {
            user.removeSongFromPlaylist(popPlaylist, allSongs.get(2));
        }

        System.out.println("\nSongs in '" + popPlaylist.getName() + "' after removal: " + popPlaylist.getSongs());

        // Delete a playlist
        user.deletePlaylist(rockPlaylist);

        scanner.close();
    }
}