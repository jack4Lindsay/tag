import javax.swing.JComponent;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.awt.geom.Rectangle2D;
/*
	The other player class! This is the class
	that displays the other players we're playing with
*/
class OtherPlayer extends JComponent implements Runnable{
	Thread t;
	int tt = 2;
	boolean alive = true;
	int x = 1, y = 1, s = Nexus.size, prevx = 0, prevy = 0, num = 0;
	BufferedImage im = Nexus.im;
	int skin = 0;
	int anim = 0, anim2 = 0, ims = 16, direction = 0;
	int it = 0, darkened = 0;
	String name = "--------";
	// adding in the currently playing variable
	int currentlyPlaying = 0;
	OtherPlayer(){
		setBounds(-s,-s,s,s);
		t = new Thread(Nexus.op,this);
		t.start();
	}
	public void paintComponent(Graphics com){
		Graphics2D g = (Graphics2D) com;
		// if we're playing and they're not, or they are
		// invisible, then force them to paint with numSkins
		if ((Nexus.currentlyPlaying == 1 && currentlyPlaying == 0) || skin == Nexus.numSkins) {
			g.drawImage(im,0,0,s,s,(anim*ims)+(Nexus.numSkins*(ims*4))+(direction*ims),(anim2*ims),ims+(anim*ims)+(Nexus.numSkins*(ims*4))-(direction*ims),ims+(anim2*ims),null);
		// this is the regular painting, had to add the conditional above to make sure we don't go out of bounds with the customSkins array
		} else if (Nexus.customSkins[skin] == Nexus.numSkins) {
			g.drawImage(im,0,0,s,s,(anim*ims)+(skin*(ims*4))+(direction*ims),(anim2*ims),ims+(anim*ims)+(skin*(ims*4))-(direction*ims),ims+(anim2*ims),null);
		// custom skin drawing
		} else {
			g.drawImage(Nexus.imCustom,0,0,s,s,(anim*ims)+(Nexus.customSkins[skin]*(ims*4))+(direction*ims),(anim2*ims),ims+(anim*ims)+(Nexus.customSkins[skin]*(ims*4))-(direction*ims),ims+(anim2*ims),null);
		}
	}
	// this is the function that actually INTAKES the new conditions for the other player.
	// when we receive data about the other player, it comes through a call of this function
	// and their data is updated
	void sendData(int inpNum, int inpx, int inpy, int inpSkin, int a, int a2, int inpIt, int inpDarkened, int currPlaying, String inpName){
		num = inpNum;
		prevx = x;
		prevy = y;
		x = inpx;
		y = inpy;
		skin = inpSkin;
		// in the case that this other player has disconnected,
		// set their direction back to default
		if (x == 1 && x != prevx) {
			direction = 0;
		// otherwise just do regular direction changing code
		} else if (x < prevx) {
			direction = 0;
		} else if (x > prevx) {
			direction = 1;
		}
		anim = a;
		anim2 = a2;
		it = inpIt;
		darkened = inpDarkened;
		currentlyPlaying = currPlaying;
		name = inpName;
	}
	public void run(){
		while(alive == true){
			if(x != 1 && y != 1){
				setBounds((Nexus.l/2)-(s/2)-x+Nexus.relx,(Nexus.h/2)-(s/2)-y+Nexus.rely,s,s);
			}else{
				setBounds(-s,-s,s,s);
			}
			try{t.sleep(tt);}catch(Exception e){}
		}
	}
}
