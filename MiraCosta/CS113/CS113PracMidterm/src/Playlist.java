import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;

public class Playlist {

    ArrayList<Song> playlist = new ArrayList<Song>();

    Playlist() {

    }

    Playlist(Song song) {
        playlist.add(song);
    }

    Playlist(String name, int duration) {
        Song song = new Song(name, duration);
        playlist.add(song);
    }

    public void addSong(Song song) {
        playlist.add(song);
    }

    public void removeSong(Song song) {
        playlist.remove(song);
    }

    public void sortSongs() {
        playlist.sort(Comparator.comparing(Song::getName));
    }

    public void playLastAddedSong() {
        Song song = playlist.getLast();
        playlist.removeLast();
        playlist.addFirst(song);
    }

    @Override
    public String toString() {
        String playlistString = new String();
        for(Song song : playlist) {
            playlistString += song.toString() + "\n";
        }
        return playlistString;
    }


}
