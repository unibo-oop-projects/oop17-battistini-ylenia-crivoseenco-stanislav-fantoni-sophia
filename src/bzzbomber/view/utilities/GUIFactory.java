package bzzbomber.view.utilities;
import javax.swing.JButton;
import javax.swing.JFrame;

public interface GUIFactory {

    JFrame createBasicFrame();

    JButton createNameImageButton(final String image, final String namebutton);

    JButton createImageButton(final String image, final int width, final int height);

    JButton createBackButton();

    
}
