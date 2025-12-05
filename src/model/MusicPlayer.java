package model;

public class MusicPlayer {
    private Song currentsSong;
    private boolean isPlaying;

    public void play(Song song) {
        if (song != null) {
            this.currentsSong = song;
            this.isPlaying = true;
            System.out.println("Playing : " + this.currentsSong.getTitle() + "by" + this.currentsSong.getArtist());
        }
    }

    public void pause() {
        if (isPlaying) {
            isPlaying = false;
            System.out.println("Paused : " + currentsSong.getTitle());
        } else {
            System.out.println("No song is currently playing");
        }
    }

    public void resume() {
        if (currentsSong != null) {
            if (!isPlaying) {
                isPlaying = true;
                System.out.println("Already the song is playing");
            }
        } else {
            System.out.println("No Song to resume");
        }
    }

    public void stop() {
        if (currentsSong != null) {
            System.out.println("Stopped : " + currentsSong.getTitle());
            currentsSong = null;
            isPlaying = false;
        }
        else {
            System.out.println("No song is currently playing");
        }
    }
}