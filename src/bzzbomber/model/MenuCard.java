package bzzbomber.model;
import java.util.LinkedList;
import java.util.List;

import javax.swing.ImageIcon;



public class MenuCard {

    public static final int NUMBERCARD = 3;
    private static final int INITLIST = 0;

    private List<AvatarCard> avatarList = new LinkedList<>();
    private int index = 0;

    public MenuCard() {
        this.avatarList.add(new AvatarCard("res/card1.png", "Otto"));
        this.avatarList.add(new AvatarCard("res/card2.png", "Tre"));
        this.avatarList.add(new AvatarCard("res/card3.png", "Asso"));
    }

    public ImageIcon getActualIcon() {
        return this.avatarList.get(this.index).getCard();
    }
    
    public int getIndex() {
        return this.index;
    }
    
    public String getActualText() {
        return this.avatarList.get(this.index).getName();
    }

    public void slideRight () {
        if(this.index < (NUMBERCARD - 1)) {
            this.index++;
        }else {
            this.index=INITLIST;
        }
    }

    public void slideLeft() {
        if(this.index > INITLIST) {
            this.index--;
        }else {
            this.index=(NUMBERCARD-1);
        }
    }

}
