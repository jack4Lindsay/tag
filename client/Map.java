import javax.swing.JComponent;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Color;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
/*
	The map class! Displays the map
*/
class Map extends JComponent{
	int seed = 0;
	int lal = Nexus.landImageLength, lah = Nexus.landImageHeight;

	Map(){
		setBounds(0,0,Nexus.l,Nexus.h);
	}
	public void paintComponent(Graphics com){
		Graphics2D g = (Graphics2D) com;
		// let's paint a blank black rectangle so
		// we can basically clear the screen
		g.setColor(Color.BLACK);
		g.fillRect(0,0,Nexus.l,Nexus.h);
		// here's the main function of this class,
		// drawing the map!
		g.drawImage(Nexus.land,
				(Nexus.l/2)-(lal)+Nexus.relx,
				(Nexus.h/2)-(lah)+Nexus.rely+(Nexus.size/2),
				(Nexus.l/2)+Nexus.relx,
				(Nexus.h/2)+Nexus.rely+(Nexus.size/2),
				0,0,lal,lah,
				null);
	}
	void change(){
		// if we change the size of the window
		setBounds(0,0,Nexus.l,Nexus.h);
	}
}
