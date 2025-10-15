package co.edu.uniquindio.poo;

public class SpotifyAdapter implements MusicSource{
    private Spotify spotify;

    public SpotifyAdapter(Spotify spotify) {
        this.spotify = spotify;
    }

    @Override
    public void playSong(String title) {
        spotify.startSong(title);
    }
}
