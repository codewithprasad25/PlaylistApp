package model;

public class Song {
    private String id;
    private String title;
    private String album;
    private String artist;
    private double duration;

    public Song(String id, String title, String artist, String album, double duration){
        this.id = id;
        this.title = title;
        this.artist = artist;
        this.album = album;
        this.duration = duration;
    }
                //Getter

    public String getAlbum() {
        return album;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getArtist() {

        return artist;
    }

    public double getDuration() {

        return duration;
    }

    @Override
    public String toString() {
        return "Song{" +
                "id='" + id + '\'' +
                ", title='" + title + '\'' +
                ", album='" + album + '\'' +
                ", artist='" + artist + '\'' +
                ", duration=" + duration +
                '}';
    }
}

