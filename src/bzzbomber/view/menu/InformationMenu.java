package bzzbomber.view.menu;

import java.awt.TextArea;

import javax.swing.JFrame;

import bzzbomber.view.utilities.MenuFactory;

public class InformationMenu implements Menu{
   
    private MenuFactory menu;
    private JFrame frame;
    private TextArea informationText; 
    
    public InformationMenu() {
        this.menu = new MenuFactory();
        this.frame = menu.createBasicFrame();
        this.informationText = new TextArea(" ");
        this.informationText.setEditable(false);
        
        readRules();
    }
    
    private void readRules() {
        this.frame.add(this.informationText);
        /* leggerà da file le regole di gioco*/
    }

    @Override
    public void show() {
        this.frame.setVisible(true);
    }
    
    

}
