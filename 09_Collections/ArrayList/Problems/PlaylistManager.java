// Topic - 5 : Playlist Manager

/*
 * PLAYLIST MANAGER
 *
 * Add songs, remove a song, and display the current playlist.
 */

import java.util.ArrayList;

public class PlaylistManager {
    public static void main(String[] args) {
        ArrayList<String> playlist = new ArrayList<>();

        playlist.add("Kesariya");
        playlist.add("Ilahi");
        playlist.add("Apna Bana Le");
        playlist.add("Heeriye");

        System.out.println("Original playlist: " + playlist);

        playlist.remove("Ilahi");
        playlist.add(1, "Tum Se Hi");

        System.out.println("Updated playlist:");
        for (int i = 0; i < playlist.size(); i++) {
            System.out.println((i + 1) + ". " + playlist.get(i));
        }
    }
}
