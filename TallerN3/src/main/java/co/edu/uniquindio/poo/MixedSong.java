package co.edu.uniquindio.poo;

public abstract class MixedSong implements Song {
    protected Song decoratedSong; //Decorator

    public MixedSong (Song song) {
        this.decoratedSong = song;
    }

    public void play() {
        decoratedSong.play();
    }

}
