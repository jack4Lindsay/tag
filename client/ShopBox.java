import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Color;
import java.awt.Font;
import java.awt.image.BufferedImage;
import java.awt.geom.Rectangle2D;
import java.awt.event.MouseEvent;
/*
	The shop box class! This displays a skin and gives the
	player the ability to click on it to purchase the skin
*/
class ShopBox extends TemplateBox{
	static int shopButtonSize = 128;
	int type = 0;
	BufferedImage im = Nexus.im, coin = Nexus.coin;
	int ims = shopButtonSize/2;
	int cost = 10;
	JLabel costDisplay = new JLabel("" + cost);
	boolean purchased = false;
	String desc = "DEFAULT DESC";
	JLabel description = new JLabel(desc);
	Font descFont = new Font("Arial",1,12);
	ShopBox(int inpx, int inpy, int inpt){
		super(inpx, inpy, shopButtonSize, shopButtonSize);
		type = inpt;

		description.setBounds(0,0,l,h/4);
		description.setFont(descFont);
		description.setVerticalAlignment(SwingConstants.CENTER);
		description.setHorizontalAlignment(SwingConstants.CENTER);
		add(description);

		costDisplay.setBounds(l/4,(3*h)/4,l/2,h/4);
		costDisplay.setFont(Nexus.font);
		costDisplay.setVerticalAlignment(SwingConstants.CENTER);
		costDisplay.setHorizontalAlignment(SwingConstants.CENTER);
		add(costDisplay);
	}
	// some functions for when we move in the shop or adjust the window
	void change(int inpx, int inpy){
		x = inpx;
		y = inpy;
		setBounds(x,y,l,h);
	}
	void moveLeft(){
		x-=(l+8);
		setBounds(x,y,l,h);
	}
	void moveRight(){
		x+=(l+8);
		setBounds(x,y,l,h);
	}
	// updating components of the shop box
	void updateCost(){
		costDisplay.setText("" + cost);
	}
	void updateDescription(String inpDesc){
		desc = inpDesc;
		description.setText(desc);
	}
	// when we actually purchase the skin
	void purchase(int a){
		if(a == 0){
			ScreenParts.coinBox.updatePoints(-cost);
			Nexus.unlockedSkins[type] = 1;
		}
		purchased = true;
		costDisplay.setVisible(false);
	}
	// painting the box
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
		if (Nexus.customSkins[type] == Nexus.numSkins) {
			g.drawImage(im,(5*l)/16,h/4,(13*l)/16,(3*h)/4,0+(64*type),0,16+(64*type),16,null);
		} else {
			g.drawImage(Nexus.imCustom,(5*l)/16,h/4,(13*l)/16,(3*h)/4,0+(64*Nexus.customSkins[type]),0,16+(64*Nexus.customSkins[type]),16,null);
		}
		if(purchased == false){
			g.drawImage(coin,(9*l)/16,(3*h)/4,(13*l)/16,h,0,0,16,16,null);
		}
	}
	// overriding mouse listener functions
	public void mouseEntered(MouseEvent me){
		mousePresent = true;
	}
	public void mouseExited(MouseEvent me){
		mousePresent = false;
	}
	public void mousePressed(MouseEvent me){
		if(Nexus.points >= cost && purchased == false){
			pressed = true;
			purchase(0);
		}
	}
	public void mouseReleased(MouseEvent me){
		pressed = false;
	}
}
