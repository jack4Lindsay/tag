import javax.swing.JComponent;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
/*
	The little pebble class! This will show a
	small kick-up dirt pebble behind the player
	as they run
*/
class Pebble extends JComponent implements Runnable{
	Thread t;
	int tt = 2;
	int x = 0, y = 0, s = Nexus.size/4;
	BufferedImage p = Nexus.pebble;
	int anim = 0, animCounter = 0, ims = 4;
	Pebble(int inpx, int inpy){
		x = inpx;
		y = inpy;
		setBounds(x+Nexus.relx,y+Nexus.rely,s,s);
		t = new Thread(Nexus.aasp,this);
		t.start();
	}
	public void paintComponent(Graphics com){
		Graphics2D g = (Graphics2D) com;
		g.drawImage(p,0,0,s,s,0+(anim*ims),0,ims+(anim*ims),ims,null);
	}
	public void run(){
		while(anim < 8){
			if(animCounter == 16){
				anim++;
				animCounter = 0;
			}else{animCounter++;}
			setLocation(x+Nexus.relx,y+Nexus.rely);
			//repaint();
			try{t.sleep(tt);}catch(Exception e){}
		}
		setVisible(false);
		Nexus.jf.remove(this);
	}
}
