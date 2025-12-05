package model;

import java.util.*;

public class Playlist {
    private String name;
    private List<Song> songs;

    public Playlist(String name){ //used when you are creating empty playlist
        this.name = name;
        this.songs = new ArrayList<>();
    }

    public Playlist(String name, List<Song> songs){  //use when you already have songs
        this.name = name;
        this.songs = songs;
    }

    public void addSongs(Song song){
        if(song != null)
            songs.add(song);
    }

    public void removeSongs(Song song){
        if(song != null)
            songs.remove(song);
    }

    public List<Song> getSongs() {
        return songs;
    }

    public String getName(){
        return name;
    }

    public double getPlaylistDuration(){
        double totalPlaylistDuration = 0;
        for(Song s : songs) {
            totalPlaylistDuration = totalPlaylistDuration + s.getDuration();
        }
        return totalPlaylistDuration;
    }
}
