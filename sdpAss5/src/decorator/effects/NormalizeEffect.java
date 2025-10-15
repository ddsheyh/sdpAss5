package decorator.effects;

import decorator.AudioEffectDecorator;
import decorator.AudioTrack;

public class NormalizeEffect extends AudioEffectDecorator {
    public NormalizeEffect(AudioTrack decoratedTrack) {
        super(decoratedTrack);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " (Normalized)";
    }

    @Override
    public void play() {
        System.out.println("Normalizing audio levels..");
        super.play();
    }

    @Override
    public double getAudioQualityScore() {
        return super.getAudioQualityScore() + 15.0;
    }
}
