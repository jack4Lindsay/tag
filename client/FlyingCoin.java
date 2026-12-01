import javax.swing.JComponent;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
/*
	Our little flying coin class! Creates a coin
	that shoots from the player to the coin box
*/
class FlyingCoin extends JComponent implements Runnable{
	Thread t;
	int tt = 2;
	boolean alive = true;
	int x = 0, y = 0, s = 32, endx = 0, endy = 0;
	BufferedImage coin = Nexus.coin;
	FlyingCoin(int inpx, int inpy, int inpEndx, int inpEndy){
		x = inpx;
		y = inpy;
		endx = inpEndx;
		endy = inpEndy;
		setBounds(x,y,s,s);
		t = new Thread(Nexus.aasp,this);
		t.start();
	}
	public void paintComponent(Graphics com){
		Graphics2D g = (Graphics2D) com;
		g.drawImage(coin,0,0,s,s,0,0,16,16,null);
	}
	public void run(){
		while(x != endx || y != endy){
			if(x < endx){
				x+=4;
			}else{x = endx;}
			if(y > endy){
				y-=4;
			}else{y = endy;}
			setLocation(x,y);
			try{t.sleep(tt);}catch(Exception e){}
		}
		setVisible(false);
		Nexus.jf.remove(this);
	}
}
