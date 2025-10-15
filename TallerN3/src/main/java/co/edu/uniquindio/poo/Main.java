package co.edu.uniquindio.poo;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Youtube youtubeApp = new Youtube();
        Spotify spotifyApp = new Spotify();

        MusicSource youtube = new YoutubeAdapter(youtubeApp);
        MusicSource spotify = new SpotifyAdapter(spotifyApp);

        // Creamos el Facade con la fuente seleccionada
        MusicPlayerFacade playerFacade = new MusicPlayerFacade(youtube);

        // Creamos una canción básica y le aplicamos un decorador
        Song song = new NormalSong("Shape of You");
        Song decoratedSong = new EchoEffect(song); // Patrón Decorator

        // Reproducimos la canción usando el Facade y el Singleton
        System.out.println("---- Reproducción desde YouTube ----");
        playerFacade.play("Shape of You");
        decoratedSong.play();

        // 5️⃣ Cambiamos de fuente a Spotify
        System.out.println("\n---- Cambiando a Spotify ----");
        playerFacade = new MusicPlayerFacade(spotify);
        playerFacade.play("Blinding Lights");

        // 6️⃣ Probamos que el Singleton sigue siendo el mismo
        System.out.println("\n---- Verificando Singleton ----");
        MusicPlayer player1 = MusicPlayer.getInstance();
        MusicPlayer player2 = MusicPlayer.getInstance();
        System.out.println("Es la misma instancia? " + (player1 == player2));
    }


}