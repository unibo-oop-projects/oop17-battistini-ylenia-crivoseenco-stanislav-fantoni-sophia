package bzzbomber.view;

import java.io.File;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

/**
 * 
 * @author Battistini Ylenia
 *
 */
public class Music  {

	private Clip clip;
	private boolean isOn;
	private final File musicFile;

	public Music() {

		this.musicFile = new File("BombermanSound.wav");
	}
	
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

	public void stopclip() {

		if (this.isOn) {
			this.clip.stop();
			this.isOn = false;
		}

	}

}

 




