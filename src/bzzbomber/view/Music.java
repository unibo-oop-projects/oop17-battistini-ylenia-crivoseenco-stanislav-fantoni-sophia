package bzzbomber.view;

import java.io.File;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

/**
 * 
 * @author Battistini Ylenia
 *
 */
public class Music {

    private Clip clip;
    private boolean isOn;
    private final File musicFile;

    /**
     * The constructor set a musicFile.
     * 
     */
    public Music() {

        this.musicFile = new File("BombermanSound.wav");
    }

    /**
     * This method 'll played song.
     */
    public void musicPlay() {

        try {
            this.clip = AudioSystem.getClip();
            this.clip.open(AudioSystem.getAudioInputStream(this.musicFile));
            this.isOn = true;
            this.clip.start();

            Thread.sleep(this.clip.getMicrosecondLength() / 1000);

        } catch (Exception e) {

        }

    }

    /**
     * This method 'll be stop song.
     */
    public void stopclip() {

        if (this.isOn) {
            this.clip.stop();
            this.isOn = false;
        }

    }

}
