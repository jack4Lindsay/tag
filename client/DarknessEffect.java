import javax.swing.JComponent;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
// simple class for the darkness effect overlay
class DarknessEffect extends JComponent{
	DarknessEffect(){
		setBounds(0,0,Nexus.l,Nexus.h);
		setVisible(false);
	}
	public void paintComponent(Graphics com){
		Graphics2D g = (Graphics2D) com;
		g.drawImage(Nexus.mist,0,0,Nexus.l,Nexus.h,0,0,1280,720,null);
	}
	void change(){
		setBounds(0,0,Nexus.l,Nexus.h);
	}
}
