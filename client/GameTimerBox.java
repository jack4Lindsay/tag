import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Color;
import java.awt.geom.Rectangle2D;
/*
	The game timer box! Shows the time left in a game.
	This extends the template box so it should have alot
	of the painting utilities built in
*/
class GameTimerBox extends TemplateBox implements Runnable{
	Thread t;
	int tt = 2;
	boolean alive = true;
	boolean active = false;
	int timerLength = 240;
	GameTimerBox(int inpx, int inpy){
		super(inpx, inpy, 64, 32, "4:00");

		t = new Thread(Nexus.aasp,this);
		t.start();
	}
	public void run(){
		while(alive == true){
			if(active == true){
				Alert newa1 = new Alert("The game has started!");
				Nexus.addAlert(newa1);
				// indicate that we're playing
				Nexus.currentlyPlaying = 1;

				// MAIN TIMER
				for(int i = 0;i<timerLength;i++){
					// if we ever find that we are no longer in a match,
					// remove all of the coins we made during that match
					if (Nexus.currentlyPlaying == 0) {
						ScreenParts.coinBox.updatePoints(-Nexus.currentMatchCoins);
						break;
					}
					// otherwise, just keep counting down
					if((timerLength-i)%60 > 9){
						setText("" + ((timerLength-i)/60) + ":" + ((timerLength-i)%60));
					}else{
						setText("" + ((timerLength-i)/60) + ":0" + ((timerLength-i)%60));
					}
					try{t.sleep(1000);}catch(Exception e){}
				}

				// if we finish the match and we're still it
				// (and this isn't a disconnect situation)
				if(Nexus.p1.it == 1 && Nexus.currentlyPlaying == 1){
					// then they lose some coins!
					ScreenParts.coinBox.updatePoints(-15);
				}

				// once we finish the game, regardless of how it finished
				// (whether we actually finished or we disconnected),
				// reset the currentMatchCoins variable, reset the timer text,
				// and indicate that we're no longer playing
				Nexus.currentMatchCoins = 0;
				setText("4:00");
				Nexus.currentlyPlaying = 0;

				// finalities
				Alert newa2 = new Alert("Finished!");
				Nexus.addAlert(newa2);
				Nexus.fileTalker.saveData();
				active = false;
			}
			try{t.sleep(tt);}catch(Exception e){}
		}
	}
}
