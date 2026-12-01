import java.util.Random;
import java.awt.Color;
class EffectsManager implements Runnable{
	/*
		This is the effects manager class. This class,
		as it is titled, manages the effects on the runners.
		If a button is pressed, the mouse-for-button
		class will change the value of the effect variable.
		Once this is done, the while loop below will detect that
		the value has changed from 0, and an effect will take
		place. A timer is set for each effect so that they each
		have a 10 second cooldown
	*/
	Thread t;
	int tt = 2;
	boolean alive = true;
	static int effect = 0, effectDuration = 10000;
	static boolean active = false;
	static Random r = new Random();
	EffectsManager(){
		t = new Thread(this);
		t.start();
	}
	public void run(){
		while(alive == true){
			if(effect != 0){
				active = true;
				if(effect == 1){
					Nexus.p1.spd = 4;
					timer();
					Nexus.p1.spd = 2;
				}else if(effect == 2){
					int tempSkin = Nexus.skin;
					Nexus.skin = Nexus.numSkins;
					Nexus.p1.invisible = true;
					timer();
					Nexus.skin = tempSkin;
					Nexus.p1.invisible = false;
				}else if(effect == 3){
					Nexus.p1.darkened = 1;
					timer();
					Nexus.p1.darkened = 0;
				}else if(effect == 4){
					int newx = r.nextInt(Nexus.landImageLength);
					if (newx % 2 != 0) {newx++;}
					int newy = r.nextInt(Nexus.landImageHeight);
					if (newy % 2 != 0) {newy++;}
					Nexus.relx = newx;
					Nexus.rely = newy;
					timer();
				}
				effect = 0;
				active = false;
			}
			try{t.sleep(tt);}catch(Exception e){}
		}
	}
	void timer(){
		ScreenParts.effectTimer.changer = Color.RED;
		for(int i = 0;i<10;i++){
			ScreenParts.effectTimer.time.setText("" + (10-i));
			try{t.sleep(1000);}catch(Exception e){}
		}
		ScreenParts.effectTimer.changer = Color.WHITE;
		ScreenParts.effectTimer.time.setText("10");
	}
}
