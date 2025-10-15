package decorator;

public class BasicTrack implements AudioTrack {
    private String title;
    private String artist;
    private double duration;

    public BasicTrack(String title, String artist, double duration) {
        this.title = title;
        this.artist = artist;
        this.duration = duration;
    }

    @Override
    public String getDescription() {
        return title + " by " + artist;
    }

    @Override
    public double getDuration() {
        return duration;
    }

    @Override
    public void play() {
        System.out.println("Playing " + getDescription());
    }

    @Override
    public double getAudioQualityScore() {
        return 70.0;
    }
}