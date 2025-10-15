package decorator;

public interface AudioTrack {
    String getDescription();
    double getDuration();
    void play();
    double getAudioQualityScore();
}
