import model.MusicPlayer;
import model.Playlist;
import model.Song;
import services.SearchService;
import services.StorageService;

import java.util.*;

public class Main {
    public static void main(String[] args) {

        //Load All Songs from storage
        List<Song> songs = StorageService.loadSongs();

        // Search service
        SearchService searchService = new SearchService(songs);
        List<Song> results = searchService.searchByTitle("Darkhaast");
        System.out.println("Song with title " + "Darkhaast");

        for (Song s : results) {
            System.out.println(s);
        }

        //Play the first song
        MusicPlayer musicPlayer = new MusicPlayer();
        musicPlayer.play(songs.get(0));
        musicPlayer.pause();
        musicPlayer.resume();
        musicPlayer.stop();

        //create a playlist

        Playlist playlist = new Playlist("Hits Of Arijit");
        playlist.addSongs(songs.get(1));
        playlist.addSongs(songs.get(2));
        System.out.println("Playlist : " + playlist.getName() + " has these songs " + playlist.getSongs());
    }
}