import javax.swing.JComponent;
/*
	The screen parts class! This contains
	most (but not all) of the visible boxes on the screen.
	Maybe one day I'll move all of these to the Nexus class
	*sigh* but for now they'll stay right here!
*/
class ScreenParts extends JComponent{
	static AbilityBox[] buttons = new AbilityBox[4];
	static EffectsTimerBox effectTimer;
	static GameTimerBox gameTimer;
	static TemplateBox coordBox, tagTeller, hostBox;
	static Arrows arrows;
	static CoinBox coinBox;
	static Shop shop;
	ScreenParts(){
		// making all of the screen parts
		setBounds(0,0,Nexus.l,Nexus.h);

		coordBox = new TemplateBox(16,16,160,40,"x: | y: ");
		add(coordBox);

		String controlsBox = "    W,A,S,D = Move Character        Q or E = Emote        Left and Right Arrow Keys = Change Skin        SHIFT = Connect to a Server        O = Disconnect From a Server";

		effectTimer = new EffectsTimerBox(Nexus.l-84,Nexus.h-416);
		add(effectTimer);

		tagTeller = new TemplateBox(16,64,128,32,"Tagger: No");
		add(tagTeller);

		gameTimer = new GameTimerBox(16,104);
		add(gameTimer);

		for(int i = 0;i<4;i++){
			buttons[i] = new AbilityBox(Nexus.l-100,Nexus.h-(160+(72*i)),i);
			add(buttons[i]);
		}

		coinBox = new CoinBox(Nexus.l-124,16,100,32,"" + Nexus.points);
		add(coinBox);

		String controlsMoreBox = "Controls:            X: Toggle Other Runner Locator (Runners Only)            SPACEBAR: Start the Match (Host Only)            B: Open \\ Close the Shop            V: Save";

		shop = new Shop();
		add(shop);
		shop.setVisible(false);

		arrows = new Arrows();
		add(arrows);
		arrows.setVisible(false);

		hostBox = new TemplateBox(256,64,Nexus.l-280,32,"You are the host of this match. Press SPACEBAR to select a random tagger and begin the match.");
		add(hostBox);
		hostBox.setVisible(false);
	}
	// adjusting for window size changes
	void change(){
		setBounds(0,0,Nexus.l,Nexus.h);
		coordBox.change(16,16,160,40);
		tagTeller.change(16,64,128,32);
		hostBox.change(256,64,Nexus.l-280,32);
		for(int i = 0;i<4;i++){
			buttons[i].change(Nexus.l-100,Nexus.h-(160+(72*i)));
		}
		effectTimer.change(Nexus.l-84,Nexus.h-416);
		gameTimer.change(16,104,64,32);
		arrows.change();
		coinBox.change(Nexus.l-124,16);
		shop.change();
	}
}
