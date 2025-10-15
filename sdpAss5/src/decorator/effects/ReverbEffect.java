package decorator.effects;

import decorator.AudioEffectDecorator;
import decorator.AudioTrack;

public class ReverbEffect extends AudioEffectDecorator {
    public ReverbEffect(AudioTrack decoratedAudioTrack) {
        super(decoratedAudioTrack);
    }

    @Override
    public String getDescription() {
        return decoratedTrack.getDescription() + " (Reverb)";
    }

    @Override
    public void play() {
        System.out.println("Applying reverb effect...");
        super.play();
    }

    @Override
    public double getAudioQualityScore() {
        return decoratedTrack.getAudioQualityScore() + 8.0;
    }
}
