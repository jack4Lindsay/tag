import javax.swing.JComponent;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
/*
	The big relative object class! This is for every
	object, relative to the player, that is in the game.
	They will paint based on the player's relative x and
	relative y variables
*/
class RelativeObject extends JComponent implements Runnable{
	Thread t;
	int tt = 2;
	boolean alive = true;
	// gx, gy = game x and y, where in the made-up game coordinate system they are
	int gx = 0, gy = 0, gl = 0, gh = 0, imx = 0, imy = 0, iml = 0, imh = 0, nf = 0;
	// sx, sy = screen x and y, this is physically where on the screen they are pasted
	// (even if that spot is outside of the game window)
	int sx = 0, sy = 0;
	boolean alwaysOnTop = false;
	int anim = 0, animCounter = 0, animSpd = 96;
	int zeroRelx = Nexus.landImageLength/2, zeroRely = Nexus.landImageHeight/2;
	// here are some variables that we'll use for checking if
	// this object blocks the players movement. blocking in itself makes the collision checking
	// take place, but the individual blocking booleans are for when certain sides are disabled
	// from blocking. This comes into play when you have 2 items EXACTLY next to each other, so
	// there's no point in trying to block the player on the sides that come in between the objects
	boolean blocking = false, blockingTop = false, blockingLeft = false, blockingBottom = false, blockingRight = false;
	int topGap = 0, leftGap = 0, bottomGap = 0, rightGap = 0;
	RelativeObject(int inpgx, int inpgy, int inpgl, int inpgh, int inpimx, int inpimy, int inpiml, int inpimh, int inpnf, boolean inpaot) {
		gx = inpgx;
		gy = inpgy;
		gl = inpgl;
		gh = inpgh;
		imx = inpimx;
		imy = inpimy;
		iml = inpiml;
		imh = inpimh;
		nf = inpnf;
		alwaysOnTop = inpaot;
		sx = (Nexus.l/2)+gx+Nexus.relx-zeroRelx;
		sy = (Nexus.h/2)-gy+Nexus.rely-zeroRely;
		setBounds(sx,sy,gl,gh);
		Nexus.jl.setLayer(this,107);
		t = new Thread(Nexus.obla,this);
		t.start();
	}
	public void paintComponent(Graphics com){
		Graphics2D g = (Graphics2D) com;
		g.drawImage(Nexus.objects,0,0,gl,gh,imx+(anim*iml),imy,imx+iml+(anim*iml),imy+imh,null);
	}
	public void updateLoc () {
		sx = (Nexus.l/2)+gx+Nexus.relx-zeroRelx;
		sy = (Nexus.h/2)-gy+Nexus.rely-zeroRely;
		setLocation(sx,sy);
	}
	// we'll use this function for setting the boundary gaps
	// which indicate where in this object's bounds block the
	// player's movement
	public void setBoundaryGaps (int inpTop, int inpLeft, int inpBottom, int inpRight) {
		// if one of these is inputted as -1, then we'll say that that side is NOT
		// checking for collision. HOWEVER, its value will not be set to -1, because
		// this will bother the collision process (I didn't want to rework the collision
		// logic just for this new input situation). Instead, we'll have another
		// variable for each side, and if that side is inputted as -1, then we set the
		// actual gap to 0 and keep the variable as false for blocking on that side
		blocking = true;
		if (inpTop == -1) {
			topGap = 0;
		} else {
			topGap = inpTop;
			blockingTop = true;
		}
		if (inpLeft == -1) {
			leftGap = 0;
		} else {
			leftGap = inpLeft;
			blockingLeft = true;
		}
		if (inpBottom == -1) {
			bottomGap = 0;
		} else {
			bottomGap = inpBottom;
			blockingBottom = true;
		}
		if (inpRight == -1) {
			rightGap = 0;
		} else {
			rightGap = inpRight;
			blockingRight = true;
		}
	}
	// we'll use this function to check if the player
	// should be blocked
	public void checkBoundaries () {
		if (blocking == true) {
			// if this object is indeed blocking, then let's start checking the boundaries to see if the player has crossed them

			// (if the top bound of the object is above the bottom edge of the player AND the bottom bound of the object is below the bottom edge of the player)
			// AND (if the left side of the object is further left than the right side of the player AND the right side of the object is further right than the left side of the player)
			// also, added in a 1/4th of the player's size into the equation for the left and right sides. This is because most of the skins don't quite
			// fit the entire 16-pixel width, so we'll compensate for that here to make the collision seem more natural
			if ((sy+topGap <= Nexus.p1.y+Nexus.p1.s && sy+gh-bottomGap >= Nexus.p1.y+Nexus.p1.s) && (sx+leftGap <= Nexus.p1.x+Nexus.p1.s-(Nexus.p1.s/4) && sx+gl-rightGap >= Nexus.p1.x+(Nexus.p1.s/4))) {
				// then we have a hit! Now let's see
				// how far into the object the player is
				// on each side and choose the smallest depth.
				// make sure to check to see if any given side's
				// gap is actually blocking, in which case we do not want to set
				// the smallest depth to that side, because it technically
				// should not be involved in collision
				int smallest = 255, smallestIndex = 4;
				// checking bottom depth, or how far UP into the object the player is
				if ((sy+gh-bottomGap)-(Nexus.p1.y+Nexus.p1.s) <= smallest && blockingBottom == true) {
					smallest = (sy+gh-bottomGap)-(Nexus.p1.y+Nexus.p1.s);
					smallestIndex = 0;
				}
				// checking right depth, or how far LEFT into the object the player is
				if ((sx+gl-rightGap)-(Nexus.p1.x+(Nexus.p1.s/4)) <= smallest && blockingRight == true) {
					smallest = (sx+gl-rightGap)-(Nexus.p1.x+(Nexus.p1.s/4));
					smallestIndex = 1;
				}
				// checking top depth, or how far DOWN into the object the player is
				if ((Nexus.p1.y+Nexus.p1.s)-(sy+topGap) <= smallest && blockingTop == true) {
					smallest = (Nexus.p1.y+Nexus.p1.s)-(sy+topGap);
					smallestIndex = 2;
				}
				// checking left depth, or how far RIGHT into the object the player is
				if ((Nexus.p1.x+Nexus.p1.s-(Nexus.p1.s/4))-(sx+leftGap) <= smallest && blockingLeft == true) {
					smallest = (Nexus.p1.x+Nexus.p1.s-(Nexus.p1.s/4))-(sx+leftGap);
					smallestIndex = 3;
				}

				// alright, now that we checked for all of the sides and we found the smallest depth,
				// now we need to properly block the player on the smallest depth side and
				// bump them out of the object's space

				// smallest being bottom depth
				if (smallestIndex == 0) {
					ObjectBlockingChecker.blockedTop++;
					Nexus.rely-=smallest;
				// smallest being right depth
				}else if (smallestIndex == 1) {
					ObjectBlockingChecker.blockedLeft++;
					Nexus.relx-=smallest;
				// smallest being top depth
				}else if (smallestIndex == 2) {
					ObjectBlockingChecker.blockedBottom++;
					Nexus.rely+=smallest;
				// smallest being left depth
				}else if (smallestIndex == 3) {
					ObjectBlockingChecker.blockedRight++;
					Nexus.relx+=smallest;
				}
			}
		}
	}
	// the relative object's thread process! Basically
	// animates the object (if it has an animation that is)
	public void run(){
		while(alive == true){
			if(animCounter == animSpd){
				if(anim == (nf-1)){anim = 0;}else{anim++;}
				animCounter = 0;
			}else{animCounter++;}
			try{t.sleep(tt);}catch(Exception e){}
		}
	}
}
