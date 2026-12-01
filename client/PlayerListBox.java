import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.JTextArea;
/*
	This is the player list box! This will
	show all of the players when the player
	hits the TAB key
*/
class PlayerListBox extends TemplateBox implements Runnable{
	Thread t;
	int tt = 500;
	boolean alive = true;
	JTextArea names = new JTextArea("");
	SmallPlayerIcon spis[] = new SmallPlayerIcon[Sockit.numSockets];
	PlayerListBox (int inpx, int inpy, int inpl, int inph, String inpText) {
		super(inpx, inpy, inpl, inph);

		// setting the title of the box
		text.setText(inpText);
		text.setBounds(0,20,l,40);
		text.setFont(Nexus.font);
		text.setHorizontalAlignment(SwingConstants.CENTER);
		text.setVerticalAlignment(SwingConstants.TOP);
		add(text);

		// adding in the small player icons so we
		// can see tiny animated versions of ourselves!
		// sadly have to make some hard coded distance numbers
		// so the icons match up with the text of the text area
		for (int i = 0;i<Sockit.numSockets;i++) {
			if (i % 2 == 0) {
				spis[i] = new SmallPlayerIcon((l/4)-36,(i*19)+68,i);
			} else {
				spis[i] = new SmallPlayerIcon((l/2)+12,((i-1)*19)+68,i);
			}
			add(spis[i]);
		}

		// adding in the box to show the player names
		names.setBounds(l/4,80,((3*l)/4)-8,h-88);
		names.setFont(Nexus.font);
		names.setEditable(false);
		add(names);

		t = new Thread(this);
		t.start();

		setVisible(false);
	}
	// we'll call this function periodically to update
	// the text in this box
	void updatePlayerList () {
		String nms = "";
		for (int i = 0;i<Sockit.numSockets;i++) {
			// grabbing the name of the other player
			if (i != Nexus.num) {
				nms = nms.concat(Nexus.otherPlayers[i].name);
			// if we come across the spot which contains
			// our data, just concat our name instead
			} else {
				nms = nms.concat(Nexus.name);
			}
			// now let's format the text with either a newline or tab grouping
			if (i % 2 == 0) {
				nms = nms.concat("\t\t");
			} else {
				nms = nms.concat("\n\n");
			}
		}
		// now that we formed the string, let's set the text area to it
		names.setText(nms);
	}
	public void run () {
		while (alive == true) {
			updatePlayerList();
			try {t.sleep(tt);} catch (Exception e) {}
		}
	}
}