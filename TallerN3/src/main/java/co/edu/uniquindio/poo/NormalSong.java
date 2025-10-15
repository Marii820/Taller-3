package co.edu.uniquindio.poo;

public class NormalSong implements Song {
    private String title;

    public NormalSong(String title) {
        this.title = title;
    }

    @Override
    public void play() {
        System.out.println("Reproduciendo canción: " + title);
    }
}
