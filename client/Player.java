import javax.swing.JComponent;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.awt.geom.Rectangle2D;
/*
	The player class! This is the class that
	shows our player and whatnot
*/
class Player extends JComponent implements Runnable{
	Thread t;
	int tt = 8;
	boolean alive = true;
	int s = Nexus.size, spd = 2;
	int x = (Nexus.l/2)-(s/2), y = (Nexus.h/2)-(s/2);
	boolean ml = false, mr = false, mu = false, md = false;
	BufferedImage playerSkins = Nexus.im, playerInv = Nexus.imInv;
	int anim = 0, anim2 = 0, ims = 16, animCounter = 0, direction = 0, animSpd = 32;
	int boundaryX = Nexus.landImageLength, boundaryY = Nexus.landImageHeight;
	boolean emote1 = false, emote2 = false, stunned = false;
	int it = 0;
	boolean invisible = false;
	int darkened = 0;
	// some variables for the object blocking function in the relative object class
	boolean blockedTop = false, blockedLeft = false, blockedBottom = false, blockedRight = false;
	// adding in togglability to the emotes!
	boolean toggleEmote1 = false, toggleEmote2 = false;
	Player(){
		setBounds(x,y,s,s);
		t = new Thread(this);
		t.start();
	}
	public void paintComponent(Graphics com){
		Graphics2D g = (Graphics2D) com;
		if(invisible == false){
			if (Nexus.skin == Nexus.numSkins) {
				// if we're meant to be stunned, just paint using the usual skin file. This was added because the
				// below else if statement caused an out of bounds error when we tried to use Nexus.numSkins as our skin
				g.drawImage(playerSkins,0,0,s,s,(anim*ims)+(Nexus.skin*(ims*4))+(direction*ims),(anim2*ims),ims+(anim*ims)+(Nexus.skin*(ims*4))-(direction*ims),ims+(anim2*ims),null);
			} else if (Nexus.customSkins[Nexus.skin] == Nexus.numSkins) {
				// if the skin we selected isn't custom, then just paint using the usual skin file
				g.drawImage(playerSkins,0,0,s,s,(anim*ims)+(Nexus.skin*(ims*4))+(direction*ims),(anim2*ims),ims+(anim*ims)+(Nexus.skin*(ims*4))-(direction*ims),ims+(anim2*ims),null);
			} else {
				// if the skin is custom
				g.drawImage(Nexus.imCustom,0,0,s,s,(anim*ims)+(Nexus.customSkins[Nexus.skin]*(ims*4))+(direction*ims),(anim2*ims),ims+(anim*ims)+(Nexus.customSkins[Nexus.skin]*(ims*4))-(direction*ims),ims+(anim2*ims),null);
			}
		}else{
			// if we're invisible
			g.drawImage(playerInv,0,0,s,s,(anim*ims)+(direction*ims),(anim2*ims),ims+(anim*ims)-(direction*ims),ims+(anim2*ims),null);
		}
	}
	void change(){
		x = (Nexus.l/2)-(s/2);
		y = (Nexus.h/2)-(s/2);
		setBounds(x,y,s,s);
	}
	// the emote function!
	void emote(int em){
		anim2 = em+1;
		for(int i = 0;i<4;i++){
			anim = i;
			try{t.sleep(tt*(animSpd/2));}catch(Exception e){}
		}
	}
	// function for when we are tagged
	void stun(){
		int currSkin = Nexus.skin;
		for(int i = 0;i<20;i++){
			Nexus.skin = Nexus.numSkins;
			try{t.sleep(125);}catch(Exception e){}
			Nexus.skin = currSkin;
			try{t.sleep(125);}catch(Exception e){}
		}
		Nexus.skin = currSkin;
		stunned = false;
	}
	// our player's thread process. Lots of animation code here
	public void run(){
		while(alive == true){
			// if we're stunned, then do the stun
			if(stunned == true){
				stun();
			}
			
			// movement logic
			//------------------------------------------------
			// if we're moving left
			if(ml == true){
				if(Nexus.relx < boundaryX && blockedLeft == false){
					Nexus.relx+=spd;
					if(it == 1){Nexus.relx+=spd;}
					if (Nexus.relx > boundaryX) {Nexus.relx-=spd;}
				}
				direction = 1;
			}
			// if we're moving right
			if(mr == true){
				if(Nexus.relx > 0 && blockedRight == false){
					Nexus.relx-=spd;
					if(it == 1){Nexus.relx-=spd;}
					if (Nexus.relx < 0) {Nexus.relx+=spd;}
				}
				direction = 0;
			}
			// if we're moving up
			if(mu == true){
				if(Nexus.rely < boundaryY && blockedTop == false){
					Nexus.rely+=spd;
					if(it == 1){Nexus.rely+=spd;}
					if (Nexus.rely > boundaryY) {Nexus.rely-=spd;}
				}
			}
			// if we're moving down
			if(md == true){
				if(Nexus.rely > 0 && blockedBottom == false){
					Nexus.rely-=spd;
					if(it == 1){Nexus.rely-=spd;}
					if (Nexus.rely < 0) {Nexus.rely+=spd;}
				}
			}

			// animation logic
			//------------------------------------------------
			// if we're emoting with emote 2, then change the anim2 variable
			// as well as the speed of animation
			if (emote2 == true) {
				anim2 = 3;
				animSpd = 16;
			// if were using emote 1 (this does mean that emote 2
			// takes precedence)
			} else if (emote1 == true) {
				anim2 = 2;
				animSpd = 16;
			// if we are moving at all, then change anim2 to 1, which
			// indicates to the paint function above that we want to
			// use row 2 (index 1), the moving animation row
			} else if (ml == true || mr == true || mu == true || md == true) {
				anim2 = 1;
				animSpd = 32;
			// otherwise keep it at 0 for the standing still animation row
			} else {
				anim2 = 0;
				animSpd = 32;
			}
			// here's where the animCounter changes the animaton frame. Once animCounter
			// comes up to the animSpd variable's value, then the frame changes. So, the smaller
			// the animSpd, the quicker the animation
			if (animCounter >= animSpd) {
				if(anim == 3){anim = 0;}else{anim++;}
				// the pebble dropping behind us! Is disabled for flying characters, and it's only
				// for when we're moving (not emoting or still)
				if(anim2 == 1 && invisible == false && (Nexus.skin < 13 || Nexus.skin > 18) && (Nexus.skin < 50 || Nexus.skin > 55)){
					try{
						Pebble newPebble = new Pebble((x+((3 * s)/8))-Nexus.relx,(y+((3* s)/4))-Nexus.rely);
						Nexus.jf.add(newPebble);
						Nexus.jl.setLayer(newPebble,103);
					}catch(Exception e){}
				}
				animCounter = 0;
			} else {animCounter++;}
			ScreenParts.coordBox.setText("x: " + (-1*(Nexus.relx-(boundaryX/2))) + "| y: " + (Nexus.rely-(boundaryY/2)));
			try{t.sleep(tt);}catch(Exception e){}
		}
	}
}
