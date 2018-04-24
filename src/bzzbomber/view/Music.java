package bzzbomber.view;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

import sun.audio.AudioPlayer;
import sun.audio.AudioStream;

/**
 * 
 * @author Battistini Ylenia
 *
 */
public class Music {

    private Clip clip;
    private boolean isOn;
    private AudioStream as;
    private InputStream  musicFile;

    /**
     * The constructor set a musicFile.
     * 
     */
    public Music() {

//    	this.musicFile= Music.class.getResourceAsStream("preferences/BombermanSound.mp3");
    }

    /**
     * This method 'll played song.
     */
    public void musicPlay() {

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
		this.musicFile = Music.class.getResourceAsStream("preferences/BombermanSound.mp3");

		try (BufferedReader r = new BufferedReader(new InputStreamReader(this.musicFile))) {
			AudioInputStream audio = AudioSystem.getAudioInputStream(this.musicFile);

			this.clip = AudioSystem.getClip();
			this.clip.open(audio);
			clip.loop(100);
		} catch (Exception e) {

		}
	}
    
  

    /**
     * This method 'll be stop song.
     */
    public void stopclip() {

        if (this.isOn) {
            this.clip.close();
            this.isOn = false;
        }

    }

}
