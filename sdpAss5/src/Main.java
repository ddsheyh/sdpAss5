import decorator.AudioTrack;
import decorator.BasicTrack;
import decorator.effects.ReverbEffect;
import decorator.effects.BassBoostEffect;
import decorator.effects.NormalizeEffect;
import facade.MusicPlayerFacade;

public class Main {
    public static void main(String[] args) {
        System.out.println("Music Streaming Service\n");

        System.out.println("--- Decorator Pattern ---");
        AudioTrack track = new BasicTrack("Tunnel Vision", "DooMee & Полка", 1.26);

        track = new ReverbEffect(track);
        track = new BassBoostEffect(track);
        track = new NormalizeEffect(track);

        track.play();
        System.out.println("Final track: " + track.getDescription());
        System.out.println("Audio Quality: " + track.getAudioQualityScore() + "/100");

        System.out.println("\n--- Facade Pattern Demo ---");
        MusicPlayerFacade player = new MusicPlayerFacade();

        player.playEnhancedTrack("Нечто", "Маленький ярче", 1.34, true, true, false);
        player.getPlayerStatus();

        player.setVolume(75.0);
        player.stop();

        System.out.println("\n--- Playing another track ---");
        player.playEnhancedTrack("Порш", "OG Buda", 3.00, false, true, true);
        player.getPlayerStatus();
    }
}