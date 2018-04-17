package bzzbomber.view;

import java.applet.Applet;
import java.applet.AudioClip;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

import sun.audio.AudioData;
import sun.audio.AudioPlayer;
import sun.audio.AudioStream;
import sun.audio.ContinuousAudioDataStream;


/**
 * 
 * @author Battistini Ylenia
 *
 */
public class Music  {

	private AudioClip music;
	
	private boolean isOn=false;

	public Music() {
		
		AudioPlayer MGP = AudioPlayer.player;
		AudioStream BGM;
		AudioData MD;
		ContinuousAudioDataStream loop = null;
		/*
		try {
			BGM=new AudioStream(new FileInputStream("res/sounds/BombermanSound.wav"));
			MD=BGM.getData();
			loop=new ContinuousAudioDataStream(MD);
		}catch (IOException error) {}
		
		MGP.start(loop);
		*/
		/*AudioInputStream audio = AudioSystem.getAudioInputStream("res/sounds/BombermanSound.wav");
				Clip clip = AudioSystem.getClip();
				clip.open(audio);*/

	}/*
		try {
	        final URL url = this.getClass().getResource("res/sounds/BombermanSound.wav");
	        final AudioInputStream audio = AudioSystem.getAudioInputStream(url);
	        final FloatControl gainControl = (FloatControl) this.music.getControl(FloatControl.Type.MASTER_GAIN);
	        gainControl.setValue((float) (Math.log(volume) / Math.log(10.0) * 20.0));
	        this.music = AudioSystem.getClip();
	        audio.close();
	    } catch (UnsupportedAudioFileException e) {
	        System.err.println(e.getMessage());
	    } catch (IOException e) {
	        System.err.println(e.getMessage());
	    } catch (LineUnavailableException e) {
	        System.err.println(e.getMessage());
	    }
		
	}*/
	
	
	public void musicPlay() {
		
		/*try {
			BGM = new  AudioStream(new FileInputStream("res/preferences/BombermanSound.mp3"));
			MD= BGM.getData();
			loop= new ContinuousAudioDataStream(MD);
		}catch ( IOException error) {}
		this.isOn=true;
		MGP.start(loop);*/
		this.music.play();

	    }
	  


	public void stopclip() {
		
		 if(this.isOn) {
			 this.music.stop();
			 this.isOn=false;
		 }
		
	}

}




