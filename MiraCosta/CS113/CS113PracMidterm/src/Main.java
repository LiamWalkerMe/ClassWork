public class Main {
    public static void main(String[] args) {
        Song song1 = new Song("Birds of a Feather", 250);
        Song song2 = new Song("Espresso", 198);
        Song song3 = new Song("I Had Some Help", 220);
        Song song4 = new Song("Not Like Us", 270);
        Song song5 = new Song("Good Luck, Babe!", 230);
        Song song6 = new Song("Pink Skies", 210);
        Song song7 = new Song("Million Dollar Baby", 205);
        Song song8 = new Song("Lose Control", 200);
        Song song9 = new Song("Fortnight", 242);
        Song song10 = new Song("Beautiful Things", 215);

        Playlist playlist = new Playlist();

        playlist.addSong(song1);
        playlist.addSong(song2);
        playlist.addSong(song3);
        playlist.addSong(song4);
        playlist.addSong(song5);
        playlist.addSong(song6);
        playlist.addSong(song7);
        playlist.addSong(song8);
        playlist.addSong(song9);
        playlist.addSong(song10);

        System.out.println("Unsorted Songs:\n");
        System.out.println(playlist);

        playlist.sortSongs();
        System.out.println("Sorted Songs:\n");
        System.out.println(playlist);
    }
}
