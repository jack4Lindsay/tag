import javax.swing.JComponent;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.awt.geom.Rectangle2D;
/*
	The small player icon class! This will be
	the tiny version of the player shown
	specifically in the PlayerListBox
*/
class SmallPlayerIcon extends JComponent {
	static int s = Nexus.size/2;
	int x = 0, y = 0, num = 0;
	int ims = 16;
	SmallPlayerIcon(int inpx, int inpy, int inpNum){
		x = inpx;
		y = inpy;
		num = inpNum;
		setBounds(x,y,s,s);
	}
	// small function to change the number of who this icon is looking at
	void setNumber (int inpNum) {
		num = inpNum;
	}
	public void paintComponent(Graphics com){
		Graphics2D g = (Graphics2D) com;
		// if were actually just looking at ourselves
		if (num == Nexus.num) {
			// taken from the Player class and reworked to point to all of
			// the player's variables
			if(Nexus.p1.invisible == false) {
				if (Nexus.skin == Nexus.numSkins) {
					// if we're meant to be stunned, just paint using the usual skin file. This was added because the
					// below else if statement caused an out of bounds error when we tried to use Nexus.numSkins as our skin
					g.drawImage(Nexus.im,0,0,s,s,(Nexus.p1.anim*ims)+(Nexus.skin*(ims*4))+(Nexus.p1.direction*ims),(Nexus.p1.anim2*ims),ims+(Nexus.p1.anim*ims)+(Nexus.skin*(ims*4))-(Nexus.p1.direction*ims),ims+(Nexus.p1.anim2*ims),null);
				} else if (Nexus.customSkins[Nexus.skin] == Nexus.numSkins) {
					// if the skin we selected isn't custom, then just paint using the usual skin file
					g.drawImage(Nexus.im,0,0,s,s,(Nexus.p1.anim*ims)+(Nexus.skin*(ims*4))+(Nexus.p1.direction*ims),(Nexus.p1.anim2*ims),ims+(Nexus.p1.anim*ims)+(Nexus.skin*(ims*4))-(Nexus.p1.direction*ims),ims+(Nexus.p1.anim2*ims),null);
				} else {
					// if the skin is custom
					g.drawImage(Nexus.imCustom,0,0,s,s,(Nexus.p1.anim*ims)+(Nexus.customSkins[Nexus.skin]*(ims*4))+(Nexus.p1.direction*ims),(Nexus.p1.anim2*ims),ims+(Nexus.p1.anim*ims)+(Nexus.customSkins[Nexus.skin]*(ims*4))-(Nexus.p1.direction*ims),ims+(Nexus.p1.anim2*ims),null);
				}
			} else {
				// if we're invisible
				g.drawImage(Nexus.imInv,0,0,s,s,(Nexus.p1.anim*ims)+(Nexus.p1.direction*ims),(Nexus.p1.anim2*ims),ims+(Nexus.p1.anim*ims)-(Nexus.p1.direction*ims),ims+(Nexus.p1.anim2*ims),null);
			}
		} else {
			// taken from the OtherPlayer class and made to point
			// to its designated player's variables

			// if we're playing and they're not, or they are
			// invisible, then force them to paint with numSkins
			if ((Nexus.currentlyPlaying == 1 && Nexus.otherPlayers[num].currentlyPlaying == 0) || Nexus.otherPlayers[num].skin == Nexus.numSkins) {
				g.drawImage(Nexus.im,0,0,s,s,(Nexus.otherPlayers[num].anim*ims)+(Nexus.numSkins*(ims*4))+(Nexus.otherPlayers[num].direction*ims),(Nexus.otherPlayers[num].anim2*ims),ims+(Nexus.otherPlayers[num].anim*ims)+(Nexus.numSkins*(ims*4))-(Nexus.otherPlayers[num].direction*ims),ims+(Nexus.otherPlayers[num].anim2*ims),null);
			// this is the regular painting, had to add the conditional above to make sure we don't go out of bounds with the customSkins array
			} else if (Nexus.customSkins[Nexus.otherPlayers[num].skin] == Nexus.numSkins) {
				g.drawImage(Nexus.im,0,0,s,s,(Nexus.otherPlayers[num].anim*ims)+(Nexus.otherPlayers[num].skin*(ims*4))+(Nexus.otherPlayers[num].direction*ims),(Nexus.otherPlayers[num].anim2*ims),ims+(Nexus.otherPlayers[num].anim*ims)+(Nexus.otherPlayers[num].skin*(ims*4))-(Nexus.otherPlayers[num].direction*ims),ims+(Nexus.otherPlayers[num].anim2*ims),null);
			// custom skin drawing
			} else {
				g.drawImage(Nexus.imCustom,0,0,s,s,(Nexus.otherPlayers[num].anim*ims)+(Nexus.customSkins[Nexus.otherPlayers[num].skin]*(ims*4))+(Nexus.otherPlayers[num].direction*ims),(Nexus.otherPlayers[num].anim2*ims),ims+(Nexus.otherPlayers[num].anim*ims)+(Nexus.customSkins[Nexus.otherPlayers[num].skin]*(ims*4))-(Nexus.otherPlayers[num].direction*ims),ims+(Nexus.otherPlayers[num].anim2*ims),null);
			}
		}
	}
}
