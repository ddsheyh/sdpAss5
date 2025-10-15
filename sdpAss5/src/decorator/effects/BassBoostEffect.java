package decorator.effects;

import decorator.AudioEffectDecorator;
import decorator.AudioTrack;

public class BassBoostEffect extends AudioEffectDecorator {
    public BassBoostEffect(AudioTrack decoratedTrack) {
        super(decoratedTrack);
    }

    @Override
    public String getDescription() {
        return decoratedTrack.getDescription() + " (Bass Boosted)";
    }

    @Override
    public void play() {
        System.out.println("Applying bass boost..");
        super.play();
    }

    @Override
    public double getAudioQualityScore() {
        return decoratedTrack.getAudioQualityScore() + 12.0;
    }
}
