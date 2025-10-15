package co.edu.uniquindio.poo;

public class MusicPlayerFacade {
    private MusicPlayer player;
    private MusicSource source;

    public MusicPlayerFacade(MusicSource source) {
        this.player = MusicPlayer.getInstance(); // Singleton
        this.source = source;
    }

    public void play(String song) {
        source.playSong(song);
        player.play(song);
    }

    public void stop() {
        System.out.println("Se pauso la canción");
    }
}
