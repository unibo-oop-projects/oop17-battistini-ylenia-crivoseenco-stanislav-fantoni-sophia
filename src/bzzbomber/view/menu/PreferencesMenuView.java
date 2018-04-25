package bzzbomber.view.menu;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.io.IOException;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;

import bzzbomber.game.Game;
import bzzbomber.view.GenericView;
import bzzbomber.view.Music;

/**
 * 
 * This class create a Preferences Menu.
 *
 */
public final class PreferencesMenuView implements GenericView {

    private final JFrame frame;
    private static final int TOPBOTTOM = 6;
    private static final int LEFTBOTTOM = 0;
    private static final int BOTTOM = 6;
    private static final int RIGHTPANE = 6;
    private static final double WINDOWSWIDHT = 0.65;
    private static final double WINDOWSHEIGHT = 0.7;

    /***
     * This class create a music's menu and set Key settings. The constructor
     * using @GenericView class and @GUIFactory class to create JButton JFrame and
     * so one.
     * 
     * The musicOn button and musicOff button have listener. When the musicOn button
     * 'll pressed 'll called musicPlay method in @Music class.
     * 
     * When the musicOff button 'll pressed 'll called stopclip method in @Music
     * class.
     * 
     * When the wasdON button 'll pressed 'll played with wasd key. When the wasdOFF
     * button 'll pressed 'll played with arrows key. Default: arrows key.
     * 
     */

    public PreferencesMenuView() {

        final JLabel label;
        final GUIFactory menu;
        menu = new GUIFactoryImpl();
        label = new JLabel("MUSIC:");
        label.setFont(GUIFactoryImpl.BUTTON_FONT);
        label.setBackground(Color.WHITE);
        label.setForeground(Color.RED);
        this.frame = menu.createBasicFrame();
        this.frame.setBackground(Color.WHITE);

        final JPanel buttonpanel = new JPanel(new GridBagLayout());
        buttonpanel.setBackground(Color.WHITE);
        final JPanel panelHorizontale = new JPanel(new FlowLayout());

        final JLabel name = new JLabel("KEYINPUT:");
        name.setFont(GUIFactoryImpl.BUTTON_FONT);
        name.setForeground(Color.RED);
        name.setBackground(Color.WHITE);
        final JButton musicOn = menu.createButton("On", "/preferences/Onmusic.png");
        final JButton musicOff = menu.createButton("Off", "/preferences/ofMusic.png");
        final JRadioButton wasdON = new JRadioButton("On");
        wasdON.setText("On");
        wasdON.setFont(GUIFactoryImpl.BUTTON_FONT);
        wasdON.setOpaque(true);
        wasdON.setForeground(GUIFactoryImpl.COLOR_FOREGROUND);
        wasdON.setBackground(Color.WHITE);
        final JRadioButton wasdOFF = new JRadioButton("Off");
        wasdOFF.setFont(GUIFactoryImpl.BUTTON_FONT);
        wasdOFF.setOpaque(true);
        wasdOFF.setSelected(true);
        wasdOFF.setForeground(GUIFactoryImpl.COLOR_FOREGROUND);
        wasdOFF.setBackground(Color.WHITE);
        panelHorizontale.setOpaque(false);
        final GridBagConstraints constant = new GridBagConstraints();
        constant.gridy = 0;
        constant.insets = new Insets(TOPBOTTOM, LEFTBOTTOM, BOTTOM, RIGHTPANE);
        constant.fill = GridBagConstraints.HORIZONTAL;
        buttonpanel.add(musicOn, constant);
        constant.gridy++;
        buttonpanel.add(musicOff, constant);

        final GridBagConstraints constante = new GridBagConstraints();
        constante.gridy = 0;
        constante.insets = new Insets(TOPBOTTOM, LEFTBOTTOM, BOTTOM, RIGHTPANE);
        constante.fill = GridBagConstraints.HORIZONTAL;
        panelHorizontale.add(name, constante);
        constante.gridy++;
        panelHorizontale.add(wasdON, constante);
        constante.gridy++;
        panelHorizontale.add(wasdOFF, constante);

        final JPanel imagepane = new JPanel(new BorderLayout());
        imagepane.setBackground(Color.WHITE);
        final JLabel lbl = new JLabel();
        lbl.setBackground(Color.WHITE);
        final ImageIcon imageicon = new ImageIcon(menu.createPathImage("/preferences/BombermanMusic.jpg"));
        lbl.setIcon(imageicon);
        imagepane.add(label, BorderLayout.BEFORE_FIRST_LINE);
        imagepane.add(lbl, BorderLayout.EAST);
        imagepane.add(buttonpanel, BorderLayout.WEST);
        imagepane.add(panelHorizontale, BorderLayout.AFTER_LAST_LINE);
        musicOn.addActionListener(e -> {
            AudioInputStream audioIn;
            try {
                audioIn = AudioSystem.getAudioInputStream(this.getClass().getResource("/preferences/BombermanSound.wav"));
                Clip clip;
                try {
                    clip = AudioSystem.getClip();
                    clip.open(audioIn);
                    clip.start();
                } catch (LineUnavailableException e1) {
                    e1.printStackTrace();
                }
            } catch (UnsupportedAudioFileException e1) {
                e1.printStackTrace();
            } catch (IOException e1) {
                e1.printStackTrace();
            }
//            Music.SOUNDBOMB.musicPlay();
        });

        musicOff.addActionListener(e -> {
            Music.SOUNDBOMB.stopclip();
        });

        wasdON.addActionListener(e -> {
            wasdOFF.setSelected(false);
            // this.controller.setWasd(true);

        });

        wasdOFF.addActionListener(e -> {
            wasdON.setSelected(false);
            // this.controller.setWasd(false);
        });

        this.frame.getContentPane().add(imagepane);
        this.frame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        this.frame.setSize((int) (Game.WINDOW_WIDTH * WINDOWSWIDHT), (int) (Game.WINDOW_HEIGHT * WINDOWSHEIGHT));
        this.frame.setLocationRelativeTo(null);

    }

    @Override
    public void show() {
        this.frame.setVisible(true);
    }

}
