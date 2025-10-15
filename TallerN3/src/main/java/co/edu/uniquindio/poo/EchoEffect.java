package co.edu.uniquindio.poo;

public class EchoEffect extends MixedSong{
    public EchoEffect(Song song) { super(song); }

    @Override
    public void play() {
        super.play();
        System.out.println("Se le aplicó el efecto de eco");
    }
}
