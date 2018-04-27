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
    private Clip win;
    private Clip lose;
    private boolean isOn;
    private boolean musicON;

    public Music() {
        final AudioInputStream audio;
        final AudioInputStream audioWin;
        final AudioInputStream audioLose;

        try {
            audio = AudioSystem.getAudioInputStream(this.getClass().getResource("/preferences/buono.wav"));
            audioLose = AudioSystem.getAudioInputStream(this.getClass().getResource("/preferences/LoseSound.wav"));
            audioWin = AudioSystem.getAudioInputStream(this.getClass().getResource("/preferences/WinSound.wav"));
            try {
                this.clip = AudioSystem.getClip();
                this.clip.open(audio);
                this.win = AudioSystem.getClip();
                this.win.open(audioWin);
                this.lose = AudioSystem.getClip();
                this.lose.open(audioLose);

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
        this.musicON = true;
        this.clip.loop(1);
    }

    public void musicStop() {
        if (this.isOn) {
            this.clip.stop();
            this.isOn = false;
            this.musicON = false;
            this.clip.setFramePosition(0);
        }

    }

    public void musicLoose() {
        if (this.musicON) {
            if (this.isOn) {
                this.clip.stop();
                this.isOn = false;
            }
            this.lose.setFramePosition(0);
            this.lose.start();
        }

    }

    public void musicWin() {
        if (this.musicON) {
            if (this.isOn) {
                this.clip.stop();
                this.isOn = false;
            }
            this.win.setFramePosition(0);
            this.win.start();
        }
    }

    public void setMusicOn() {
        this.musicON = false;

    }

}
