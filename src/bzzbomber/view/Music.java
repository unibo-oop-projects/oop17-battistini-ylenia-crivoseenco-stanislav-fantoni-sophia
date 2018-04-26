package bzzbomber.view;

import java.io.IOException;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

/**
 * 
 * This class set game's Music.
 *
 */
public class Music {

    private Clip clip;
    private boolean isOn;

    public Music() {
        final AudioInputStream audio;
        try {
            audio = AudioSystem.getAudioInputStream(this.getClass().getResource("/preferences/buono.wav"));
            try {
                this.clip = AudioSystem.getClip();
                this.clip.open(audio);
            } catch (LineUnavailableException e1) {
                e1.printStackTrace();
            }
        } catch (UnsupportedAudioFileException e1) {
            e1.printStackTrace();
        } catch (IOException e1) {
            e1.printStackTrace();
        }
    }

    public void musicPlay() {
        this.clip.start();
        this.isOn = true;
    }

    public void musicStop() {
        if (this.isOn) {
            this.clip.stop();
            this.isOn = false;
            this.clip.setFramePosition(0); // Riavvolgi il suono.
        }
    }
}
