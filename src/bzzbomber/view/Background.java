package bzzbomber.view;

import java.awt.Graphics;
import java.awt.Image;

public interface Background {

	 public void backgroundSwing(final String urlimage);
	 
	 void loading(final Image img);
	 
	 void paintComponent(final Graphics graph);
	 
}
