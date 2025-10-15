package decorator;

public abstract class AudioEffectDecorator implements AudioTrack {
    protected AudioTrack decoratedTrack;

    public AudioEffectDecorator(AudioTrack decoratedTrack) {
        this.decoratedTrack = decoratedTrack;
    }

    @Override
    public String getDescription() {
        return decoratedTrack.getDescription();
    }

    @Override
    public double getDuration() {
        return decoratedTrack.getDuration();
    }

    @Override
    public void play() {
        decoratedTrack.play();
    }

    @Override
    public double getAudioQualityScore() {
        return decoratedTrack.getAudioQualityScore();
    }
}
