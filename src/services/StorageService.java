package services;

import java.util.*;

import model.Song;

public class StorageService {
    public static List<Song> loadSongs() {

        List<Song> songs = new ArrayList<>();

        songs.add(new Song("1", "Shape Of You", "Ed Sheeran", "Divide", 240));
        songs.add(new Song("2", "Darkhaast", "Arijit", "Shivaay", 200));
        songs.add(new Song("3", "Levitating", "Dua Lipa", "Future Nostalgia", 180));
        return songs;

    }
}
