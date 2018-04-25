package bzzbomber.view;

import java.io.IOException;
import java.net.URL;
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
public enum Music {

    /**
     * The constructor set a musicFile.
     * 
     */
    SOUNDBOMB("/preferences/BombermanSound.wav");

    private Clip clip;
    private static volatile boolean isOn;

    Music(final String soundName) {
        // final double volume = 0.4;
        try {
            final URL url = this.getClass().getResource(soundName);
            final AudioInputStream audio = AudioSystem.getAudioInputStream(url);
            this.clip = AudioSystem.getClip();
            clip.open(audio);
            // final FloatControl gainControl = (FloatControl)
            // clip.getControl(FloatControl.Type.MASTER_GAIN);
            // gainControl.setValue((float) (Math.log(volume) / Math.log(10.0) * 20.0));
            audio.close();
        } catch (UnsupportedAudioFileException e) {
            System.err.println(e.getMessage());
        } catch (IOException e) {
            System.err.println(e.getMessage());
        } catch (LineUnavailableException e) {
            System.err.println(e.getMessage());
        }

    }

    /**
     * This method 'll played song.
     */
    public void musicPlay() {

        if (Music.isOn) {
            if (this.clip.isRunning()) {
                this.clip.stop(); // Stop the player if it is still running
            }
            this.clip.setFramePosition(0); // Rewind to the beginning
            this.clip.start(); // Start playing
            this.clip.loop(Clip.LOOP_CONTINUOUSLY);
        }
        // try (BufferedReader r = new BufferedReader(new
        // InputStreamReader(this.musicFile))){
        // this.clip = AudioSystem.getClip();
        // this.clip.open(AudioSystem.getAudioInputStream(this.musicFile));
        // this.isOn=true;
        // this.clip.start();
        // }catch(Exception e) {
        // }
        // }

        // this.musicFile=
        // Music.class.getResourceAsStream("preferences/BombermanSound.mp3");
        // try(AudioInputStream audio =
        // AudioSystem.getAudioInputStream(this.musicFile)){
        //
        // this.clip = AudioSystem.getClip();
        // this.clip.open(audio);
        // clip.loop(100);
        // }catch(Exception e) {
        //
        // }
        // this.musicFile =
        // Music.class.getResourceAsStream("preferences/BombermanSound.mp3");
        //
        // try (BufferedReader r = new BufferedReader(new
        // InputStreamReader(this.musicFile))) {
        // AudioInputStream audio = AudioSystem.getAudioInputStream(this.musicFile);
        //
        // this.clip = AudioSystem.getClip();
        // this.clip.open(audio);
        // clip.loop(100);
        // } catch (Exception e) {
        //
        // }

    }

    /**
     * This method 'll be stop song.
     */
    public void stopclip() {

        if (isOn) {
            this.clip.stop();
            isOn = false;
        }

    }

}
