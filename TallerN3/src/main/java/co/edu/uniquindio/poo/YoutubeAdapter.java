package co.edu.uniquindio.poo;

public class YoutubeAdapter implements MusicSource {
    private Youtube youtube;

    public YoutubeAdapter(Youtube youtube) {
        this.youtube = youtube;
    }

    @Override
    public void playSong(String title) {
        youtube.startSong(title);
    }
}


