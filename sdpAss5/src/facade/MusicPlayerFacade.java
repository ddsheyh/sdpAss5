package facade;

import decorator.AudioTrack;
import decorator.BasicTrack;
import decorator.effects.ReverbEffect;
import decorator.effects.NormalizeEffect;
import decorator.effects.BassBoostEffect;

public class MusicPlayerFacade {
    private AudioTrack currentTrack;
    private boolean isPlaying;
    private double volume;

    public MusicPlayerFacade() {
        this.isPlaying = false;
        this.volume = 50.0;
    }

    public void playEnhancedTrack(String title, String artist, double duration, boolean reverb, boolean bassBoost, boolean normalize) {
        System.out.println("Initializing Music Player..");

        currentTrack = new BasicTrack(title, artist, duration);

        if(reverb) {
            currentTrack = new ReverbEffect(currentTrack);
        }
        if(bassBoost) {
            currentTrack = new BassBoostEffect(currentTrack);
        }
        if(normalize) {
            currentTrack = new NormalizeEffect(currentTrack);
        }
        isPlaying = true;
        System.out.println("Volume: " + volume +"%");
        currentTrack.play();
        System.out.println("Duration: " + currentTrack.getDuration());
        System.out.println("Audio Quality Score: " + currentTrack.getAudioQualityScore());
    }

    public void stop() {
        if(isPlaying) {
            System.out.println("Stopping playback..");
            isPlaying = false;
        }
    }

    public void setVolume(double volume) {
        this.volume = Math.max(0, Math.min(100, volume));
        System.out.println("Volume set to " + this.volume +"%");
    }
    public void getPlayerStatus() {
        System.out.println("--- Player Status ---");
        System.out.println("Playing: " + isPlaying);
        System.out.println("Volume: " + volume +"%");
        if (currentTrack != null) {
            System.out.println("Current track: " + currentTrack.getDescription());
            System.out.println("Audio Quality Score: " + currentTrack.getAudioQualityScore());
        }
    }
}
