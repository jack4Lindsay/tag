import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
/*
	Our simple key listener class! Pays
	attention to the keys for our inputs,
	lots of overridden functions here
*/
class Keys extends KeyAdapter{
	public void keyPressed(KeyEvent ke){
		// movement key inputs - WASD
		if(ke.getKeyCode() == 87){Nexus.p1.mu = true;}
		if(ke.getKeyCode() == 65){Nexus.p1.ml = true;}
		if(ke.getKeyCode() == 83){Nexus.p1.md = true;}
		if(ke.getKeyCode() == 68){Nexus.p1.mr = true;}
		// server IP input popup - SHIFT
		if(ke.getKeyCode() == 16){
			if (Nexus.mainCts.appear == false) {
				Nexus.mainCts.appear = true;
			} else {
				Nexus.mainCts.appear = false;
			}
		}
		// showing the menu - ESCAPE
		if (ke.getKeyCode() == 27) {
			if (Nexus.menu.isVisible() == false) {
				Nexus.hideAllMenus();
				Nexus.menu.setVisible(true);
			} else {
				Nexus.menu.setVisible(false);
			}
		}
		// disconnecting from the server - O
		if (ke.getKeyCode() == 79) {
			Nexus.sock.disconnect();
		}
		// changing skins downwards - ARROW LEFT
		if(ke.getKeyCode() == 37 && Nexus.p1.invisible == false){
			if(Nexus.skin > 0){Nexus.skin--;}else{Nexus.skin = Nexus.numSkins-1;}
			while(Nexus.unlockedSkins[Nexus.skin] == 0){
				if(Nexus.skin > 0){Nexus.skin--;}else{Nexus.skin = Nexus.numSkins-1;}
			}
		}
		// changing skins upwards - ARROW RIGHT
		if(ke.getKeyCode() == 39 && Nexus.p1.invisible == false){
			if(Nexus.skin < Nexus.numSkins-1){Nexus.skin++;}else{Nexus.skin = 0;}
			while(Nexus.unlockedSkins[Nexus.skin] == 0){
				if(Nexus.skin < Nexus.numSkins-1){Nexus.skin++;}else{Nexus.skin = 0;}
			}
		}
		// emote 1 key - Q
		if(ke.getKeyCode() == 81){
			// if we've toggled emote 1
			if (Nexus.p1.toggleEmote1 == true) {
				if (Nexus.p1.emote1 == false) {
					Nexus.p1.emote1 = true;
				} else {
					Nexus.p1.emote1 = false;
				}
			// if it's not toggled
			} else {
				Nexus.p1.emote1 = true;
			}
		}
		// emote 2 key - E
		if(ke.getKeyCode() == 69){
			// if we've toggled emote 2
			if (Nexus.p1.toggleEmote2 == true) {
				if (Nexus.p1.emote2 == false) {
					Nexus.p1.emote2 = true;
				} else {
					Nexus.p1.emote2 = false;
				}
			// if it's not toggled
			} else {
				Nexus.p1.emote2 = true;
			}
		}
		// ability keys - top row 1-4
		if (ke.getKeyCode() > 48 && ke.getKeyCode() < 53) {
			if(Nexus.effMan.active == false && Nexus.p1.it == 0 && ScreenParts.buttons[(-1*(ke.getKeyCode()-52))].amount > 0){
				ScreenParts.buttons[(-1*(ke.getKeyCode()-52))].updateAmount();
				Nexus.effMan.effect = (-1*(ke.getKeyCode()-52)) + 1;
				if(ScreenParts.gameTimer.active == true){
					ScreenParts.coinBox.updatePoints(2);
				}
			}
		}
		// starting the game - SPACEBAR
		// if its spacebar, were the host, and were not currently playing
		if(ke.getKeyCode() == 32 && Nexus.host == 1 && Nexus.currentlyPlaying == 0){
			// let's also check to make sure that no one else
			// is currently playing in the lobby
			int anyoneElse = 0;
			for (int i = 0;i<Sockit.numSockets;i++) {
				if (Nexus.otherPlayers[i].currentlyPlaying == 1) {anyoneElse++;}
			}
			// if no one else is currently playing, then start it
			if (anyoneElse == 0) {
				Sockit.specialCommand = 4;
			}
		}
		// showing the arrows for runners - X
		if(ke.getKeyCode() == 88 && Nexus.p1.it == 0){
			if(Nexus.screenParts.arrows.isVisible() == false){
				Nexus.screenParts.arrows.setVisible(true);
			}else{
				Nexus.screenParts.arrows.setVisible(false);
			}
		}
		// shop movement downwards - N
		if(ke.getKeyCode() == 78){
			if(ScreenParts.shop.isVisible() == true && ScreenParts.shop.shopButtons[4].x < Nexus.l/4){
				for(int i = 4;i<Nexus.numSkins;i++){
					ScreenParts.shop.shopButtons[i].moveRight();
				}
			}
		}
		// shop movement upwards - M
		if(ke.getKeyCode() == 77){
			if(ScreenParts.shop.isVisible() == true && ScreenParts.shop.shopButtons[Nexus.numSkins - 1].x > (3*Nexus.l)/4){
				for(int i = 4;i<Nexus.numSkins;i++){
					ScreenParts.shop.shopButtons[i].moveLeft();
				}
			}
		}
		// opening the shop - B
		if(ke.getKeyCode() == 66){
			if(ScreenParts.shop.isVisible() == false){
				ScreenParts.shop.setVisible(true);
			}else{
				ScreenParts.shop.setVisible(false);
			}
		}
		// save key - V
		if(ke.getKeyCode() == 86){
			Nexus.fileTalker.saveData();
		}
		// player list - P
		if(ke.getKeyCode() == 80){
			if (Nexus.plb.isVisible() == false) {
				Nexus.hideAllMenus();
				Nexus.plb.setVisible(true);
			} else {
				Nexus.plb.setVisible(false);
			}
		}
	}
	// making it so that we are not moving / emoting when we release the movement / emote keys
	public void keyReleased(KeyEvent ke){
		if(ke.getKeyCode() == 87){Nexus.p1.mu = false;}
		if(ke.getKeyCode() == 65){Nexus.p1.ml = false;}
		if(ke.getKeyCode() == 83){Nexus.p1.md = false;}
		if(ke.getKeyCode() == 68){Nexus.p1.mr = false;}
		// emote 1 - only if it's not toggled
		if(ke.getKeyCode() == 81){
			if (Nexus.p1.toggleEmote1 == false) {
				Nexus.p1.emote1 = false;
			}
		}
		// emote 2 - only if it's not toggled
		if(ke.getKeyCode() == 69){
			if (Nexus.p1.toggleEmote2 == false) {
				Nexus.p1.emote2 = false;
			}
		}
	}
}
