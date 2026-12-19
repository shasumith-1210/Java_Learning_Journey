// Topic - 1 : Music Playlist Navigation

/*
 * MUSIC PLAYLIST NAVIGATION
 *
 * Practice program demonstrating LinkedList operations in a practical scenario.
 */

import java.util.*;

public class MusicPlaylistNavigation {
    public static void main(String[] args) {
        LinkedList<String> songs = new LinkedList<>(Arrays.asList("Song A", "Song B", "Song C"));
        ListIterator<String> player = songs.listIterator();
        System.out.println("Playing: " + player.next());
        System.out.println("Playing: " + player.next());
        System.out.println("Previous: " + player.previous());
        System.out.println("Playing again: " + player.next());
    }
}
