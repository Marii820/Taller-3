package co.edu.uniquindio.poo;

public class MusicPlayer {
    private static MusicPlayer instance;

    private MusicPlayer(){
    }
    //Usar Singleton para que exista un solo reproductor de música
    public static MusicPlayer getInstance () {
        if (instance == null) {
            synchronized (MusicPlayer.class) {
                if (instance == null) {
                    instance= new MusicPlayer();
                }
            }
        }
        return instance;
        }

    public void play(String song) {
        System.out.println("Reproduciendo: " + song);
    }

}
