import java.awt.image.BufferedImage;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.MouseEvent;
import java.awt.Color;
/*
	This is the arrow adjuster box class! This
	will be the arrow we use to change volumes
	and such in the menu, or choose a different
	theme. Its setup will be a little weird,
	but hopefully all of it should be managed
	in this class
*/

class ArrowAdjuster extends TemplateBox {
	static int arrowAdjusterSize = 32;
	int type = 0;
	BufferedImage im = Nexus.arrows;
	ArrowAdjuster (int inpx, int inpy, int inpt) {
		super(inpx, inpy, arrowAdjusterSize, arrowAdjusterSize);
		type = inpt;
	}
	// need to override this so we can show the arrows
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
		// now to draw the arrow! we'll use the arrows we have
		// from the runner locator arrows image file

		// if it's one of our decreasing buttons
		if (type % 2 == 0) {
			g.drawImage(im,l/4,h/4,(3*l)/4,(3*h)/4,0,0,16,16,null);
		// if it's one of our increasing buttons
		} else {
			g.drawImage(im,l/4,h/4,(3*l)/4,(3*h)/4,32,0,48,16,null);
		}
	}
	// now all of the mouse related functions, overridden
	// from TemplateBox
	public void mouseEntered(MouseEvent me){
		mousePresent = true;
	}
	public void mouseExited(MouseEvent me){
		mousePresent = false;
	}
	public void mousePressed(MouseEvent me){
		pressed = true;
		// now to determine which thing this arrow adjusts.
		// we'll determine that based on its type

		// if it's type 0, then it changes the theme downward
		if (type == 0) {
			if (Nexus.currTheme == 0) {
				Nexus.currTheme = 8;
			} else {
				Nexus.currTheme--;
			}
			TemplateBox.updateTheme();
		// if it's type 1, then it changes the theme upward
		} else if (type == 1) {
			if (Nexus.currTheme == 8) {
				Nexus.currTheme = 0;
			} else {
				Nexus.currTheme++;
			}
			TemplateBox.updateTheme();
		// if 2, then decreasing music volume
		} else if (type == 2) {
			// yes, that's meant to be -10 ;)
			if (Nexus.musicVolume > -10) {
				Nexus.musicVolume--;
			}
			Nexus.menu.musicVolumeDisplay.setText(""+Nexus.musicVolume);
		// if 3, then increasing music volume
		} else if (type == 3) {
			if (Nexus.musicVolume < 10) {
				Nexus.musicVolume++;
			}
			Nexus.menu.musicVolumeDisplay.setText(""+Nexus.musicVolume);
		// if 4, then decreasing music volume
		} else if (type == 4) {
			if (Nexus.soundEffectsVolume > 0) {
				Nexus.soundEffectsVolume--;
			}
			Nexus.menu.soundEffectsVolumeDisplay.setText(""+Nexus.soundEffectsVolume);
		// if 5, then increasing music volume
		} else if (type == 5) {
			if (Nexus.soundEffectsVolume < 10) {
				Nexus.soundEffectsVolume++;
			}
			Nexus.menu.soundEffectsVolumeDisplay.setText(""+Nexus.soundEffectsVolume);
		// if 6, then downwards changing emote toggles
		} else if (type == 6) {
			if (Nexus.toggleEmoteMode == 0) {
				Nexus.toggleEmoteMode = 3;
			} else {
				Nexus.toggleEmoteMode--;
			}
			if (Nexus.toggleEmoteMode == 0) {
				Nexus.p1.toggleEmote1 = false;
				Nexus.p1.toggleEmote2 = false;
				Nexus.menu.toggleEmoteDisplay.setText("Off");
			} else if (Nexus.toggleEmoteMode == 1) {
				Nexus.p1.toggleEmote1 = true;
				Nexus.p1.toggleEmote2 = false;
				Nexus.menu.toggleEmoteDisplay.setText("Q");
			} else if (Nexus.toggleEmoteMode == 2) {
				Nexus.p1.toggleEmote1 = false;
				Nexus.p1.toggleEmote2 = true;
				Nexus.menu.toggleEmoteDisplay.setText("E");
			} else if (Nexus.toggleEmoteMode == 3) {
				Nexus.p1.toggleEmote1 = true;
				Nexus.p1.toggleEmote2 = true;
				Nexus.menu.toggleEmoteDisplay.setText("Both");
			}
		// if 7, then upwards changing emote toggles
		} else if (type == 7) {
			if (Nexus.toggleEmoteMode == 3) {
				Nexus.toggleEmoteMode = 0;
			} else {
				Nexus.toggleEmoteMode++;
			}
			if (Nexus.toggleEmoteMode == 0) {
				Nexus.p1.toggleEmote1 = false;
				Nexus.p1.toggleEmote2 = false;
				Nexus.menu.toggleEmoteDisplay.setText("Off");
			} else if (Nexus.toggleEmoteMode == 1) {
				Nexus.p1.toggleEmote1 = true;
				Nexus.p1.toggleEmote2 = false;
				Nexus.menu.toggleEmoteDisplay.setText("Q");
			} else if (Nexus.toggleEmoteMode == 2) {
				Nexus.p1.toggleEmote1 = false;
				Nexus.p1.toggleEmote2 = true;
				Nexus.menu.toggleEmoteDisplay.setText("E");
			} else if (Nexus.toggleEmoteMode == 3) {
				Nexus.p1.toggleEmote1 = true;
				Nexus.p1.toggleEmote2 = true;
				Nexus.menu.toggleEmoteDisplay.setText("Both");
			}
		}
	}
	public void mouseReleased(MouseEvent me){
		pressed = false;
	}
}
