package bzzbomber.view.menu;

import java.awt.Graphics;
import java.awt.Image;
import java.awt.MediaTracker;
import java.awt.Toolkit;

import javax.swing.JPanel;

/**
 * This class set the frame background.
 * 
 * @author Ylenia Battistini
 */

public class ImgPanel extends JPanel {

    private static final long serialVersionUID = 10020831;
    private static final int DRAWIMAGEX = -3;
    private static final int DRAWIMAGEY = 45;
    private final Image img1;

    /**
     * The constructor set an image on JPanel.
     * 
     * @param urlimage
     *            This param is the image url to upload.
     * 
     */

    public ImgPanel(final String urlimage) {
        super();
        final Toolkit tk = Toolkit.getDefaultToolkit();
        img1 = tk.getImage(urlimage);
        final MediaTracker mt = new MediaTracker(this);
        mt.addImage(img1, 1);
        try {
            mt.waitForAll();
        } catch (InterruptedException e) {
        }
    }

    /**
     * This method paint the component actually and set the image dimension.
     * 
     * @param g
     *            Represent the component to paint.
     * 
     */

    protected void paintComponent(final Graphics g) {
        super.paintComponent(g);
        g.drawImage(img1, DRAWIMAGEX, DRAWIMAGEY, null);
    }

}
