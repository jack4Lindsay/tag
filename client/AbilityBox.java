import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Color;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.awt.event.MouseEvent;
/*
	The ability button class! These will be the buttons
	on screen that let the player know how many more of
	them they have to use
*/
class AbilityBox extends TemplateBox{
	static int abilityButtonSize = 64;
	int type = 0;
	BufferedImage im = Nexus.items;
	boolean activated = false;
	int amount = 2;
	JLabel howMany = new JLabel("" + amount);
	AbilityBox(int inpx, int inpy, int inpt){
		super(inpx, inpy, abilityButtonSize, abilityButtonSize);
		type = inpt;

		howMany.setBounds(4,4,l/4,h/4);
		howMany.setFont(Nexus.font);
		howMany.setVerticalAlignment(SwingConstants.CENTER);
		howMany.setHorizontalAlignment(SwingConstants.CENTER);
		add(howMany);
	}
	public void paintComponent(Graphics com){
		Graphics2D g = (Graphics2D) com;
		g.setColor(Color.BLACK);
		g.fill(bkgdo);
		if (pressed == true) {
			g.setColor(darkestTheme);
		} else if (mousePresent == true) {
			g.setColor(darkerTheme);
		} else {
			g.setColor(theme);
		}
		g.fill(bkgd);
		g.drawImage(im,l/8,h/8,(7*l)/8,(7*h)/8,0+(8*type),0,8+(8*type),8,null);
	}
	void change(int inpx, int inpy){
		x = inpx;
		y = inpy;
		setBounds(x,y,l,h);
		bkgdo.setFrame(0,0,l,h);
		bkgd.setFrame(4,4,l-8,h-8);
		howMany.setBounds(4,4,l/4,h/4);
	}
	// the different functions that edit the amounts
	// that we have left for this ability
	void resetAmount(){
		amount = 2;
		howMany.setText("" + amount);
	}
	void updateAmount(){
		amount--;
		howMany.setText("" + amount);
	}
	// now all of the mouse related functions, overridden
	// from TemplateBox
	public void mouseEntered(MouseEvent me){
		if(Nexus.p1.it == 0){
			mousePresent = true;
		}
	}
	public void mouseExited(MouseEvent me){
		if(Nexus.p1.it == 0){
			mousePresent = false;
		}
	}
	public void mousePressed(MouseEvent me){
		if(pressed == false && Nexus.effMan.active == false && Nexus.p1.it == 0 && amount > 0){
			pressed = true;
			updateAmount();
			Nexus.effMan.effect = type + 1;
			if(ScreenParts.gameTimer.active == true){
				ScreenParts.coinBox.updatePoints(2);
			}
		}
	}
	public void mouseReleased(MouseEvent me){
		if(pressed == true && Nexus.p1.it == 0){
			pressed = false;
		}
	}
}
