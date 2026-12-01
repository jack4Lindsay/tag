import javax.swing.JFrame;
import javax.swing.JLayeredPane;
import java.awt.Font;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.util.Random;
import java.awt.Color;
/*
	our main class! I called it
	Nexus because all of the other
	classes come here for info / objects.
	This is where we define all of our static
	items that are referenced by all of the other classes
*/
class Nexus implements Runnable{
	// making the actual window (frame)
	static JFrame jf = new JFrame("Tag!");
	static JLayeredPane jl = new JLayeredPane();
	static int l = 1280, h = 720;
	static int x = 0, y = 0;
	// defining the relative x and relative y variables. These
	// will be adjusted when we move, and EVERYTHING is affected
	// by them when painting
	static int relx = 0, rely = 0;
	// defining the player
	static Player p1;
	static Keys keys;
	static Font font = new Font("Arial",1,16);
	// setting up our socket to communicate with a server
	static Sockit sock;
	static ThreadGroup op = new ThreadGroup("Other Players"), obla = new ThreadGroup("Objects and Land"), aasp = new ThreadGroup("Alerts and Screen Parts"), b = new ThreadGroup("Background Processes");
	// setting up the other players
	static OtherPlayer[] otherPlayers = new OtherPlayer[Sockit.numSockets];
	static String ip = "";
	// have to use the class and classloader classes
	// to load resources from within the .jar file when
	// we compile and whatnot
	static Class c;
	static ClassLoader cl;
	// setting up variables for the png files we have for the characters and objects
	static BufferedImage im, imInv, objects, land, items, pebble, arrows, coin, imCustom, mist;
	// skin related variables
	static int skin = 0, numSkins = 81, size = 64;
	// random number generator
	static Random r;
	// the number of objects on the map. This may
	// be adjusted in the custom file loading class
	static int numObjects = 0;
	// setting up an array for the other relative objects
	static RelativeObject[] ros;
	// the map!
	static Map map;
	static int landImageLength = 2560, landImageHeight = 1440;
	// the display boxes we have for info, time, coordinates, etc.
	static ScreenParts screenParts;
	// the effects manager class
	static EffectsManager effMan;
	// thread stuff
	static Thread t;
	static boolean alive = true, ready = false;
	// server stuff
	static int host = 0, num = 0;
	// keeping track of our coins
	static int points = 10;
	// indicates if were currently in a game or not
	static int currentlyPlaying = 0;
	// also keeping track of the coins we make during a match
	static int currentMatchCoins = 0;
	// skin related arrays
	static int[] unlockedSkins = new int[numSkins];
	static int[] customSkins = new int[numSkins];
	// the filetalker flass for when we need to save and load!
	static FileTalker fileTalker;
	static ListenerForWindow listenerForFrame;
	static int maxAlerts = 5;
	// small array for our basic alerts
	static Alert[] alerts = new Alert[maxAlerts];
	// our little connect to server box
	static ConnectToServerBox mainCts = new ConnectToServerBox(-225,250,200,180,25,250,"Connect to Server");
	// our custom file loader!
	static CustomFileReader customFileReader;
	// and the darkness effect overlay
	static DarknessEffect darknessEffect;
	// our thread for checking object collision
	static ObjectBlockingChecker obc;
	// our layerer class
	static Layerer lay;
	// our Menu!
	static Menu menu;
	// along with the variables and objects
	// that will be adjusted with the menu
	static int currTheme = 0;
	static int musicVolume = 5;
	static int soundEffectsVolume = 5;
	static int toggleEmoteMode = 0;
	// adding in the player list box!
	static PlayerListBox plb;
	// and the name variable!
	static String name = "You";
	// and a maximum variable for its length
	static int maxNameLength = 12;
	Nexus(){
		// Setting up the frame and jlayeredpane
		jf.setDefaultCloseOperation(3);
		jf.setContentPane(jl);
		jf.setSize(l,h);
		jf.setLocation(x,y);
		jf.setBackground(Color.BLACK);
		jf.setFocusable(true);
		c = this.getClass();
		cl = c.getClassLoader();

		// setting the default for unlocked skins and
		// setting all custom skins to numSkins, indicating that they
		// do not have any custom skins set to them
		for(int i = 0;i<numSkins;i++){
			if(i < 4){
				unlockedSkins[i] = 1;
			}else{
				unlockedSkins[i] = 0;
			}
			customSkins[i] = numSkins;
		}
		// loading in player data
		fileTalker = new FileTalker();
		fileTalker.loadData();

		// trying to load the images from inside the jar
		try{
			im = ImageIO.read(cl.getResource("player.png"));
			imInv = ImageIO.read(cl.getResource("player+inv.png"));
			objects = ImageIO.read(cl.getResource("objects.png"));
			items = ImageIO.read(cl.getResource("items.png"));
			pebble = ImageIO.read(cl.getResource("pebble.png"));
			arrows = ImageIO.read(cl.getResource("arrows.png"));
			coin = ImageIO.read(cl.getResource("coin.png"));
			land = ImageIO.read(cl.getResource("land.png"));
			mist = ImageIO.read(cl.getResource("mist.png"));
		}catch(Exception e){}

		// adding in all of the screen parts
		screenParts = new ScreenParts();

		// adding in the player and setting our initial position
		p1 = new Player();
		relx = landImageLength/2;
		rely = landImageHeight/2;

		// reading in any custom file information
		customFileReader = new CustomFileReader();

		// adding in the connect to server alert
		jf.add(mainCts);
		jl.setLayer(mainCts,2012);

		// adding in the effects manager
		effMan = new EffectsManager();

		// setting up the other players, blank for now
		for(int i = 0;i<Sockit.numSockets;i++){
			otherPlayers[i] = new OtherPlayer();
		}

		// frame resizing and focus listener
		listenerForFrame = new ListenerForWindow();
		jf.addComponentListener(listenerForFrame);
		jf.addMouseListener(listenerForFrame);

		// setting up the keys
		keys = new Keys();
		jf.addKeyListener(keys);

		// setting up our network stuff
		sock = new Sockit();
		
		// setting up the random number generator
		r = new Random();

		// setting up the map
		map = new Map();

		// creating our menu
		menu = new Menu((l/2)-350,50,700,500,"Menu");
		jf.add(menu);
		jl.setLayer(menu,2014);

		// creating our player list box
		plb = new PlayerListBox((l/2)-350,50,700,500,"Player List");
		jf.add(plb);
		jl.setLayer(plb,2013);

		// adding the mist effect
		darknessEffect = new DarknessEffect();

		// adding everything in
		jf.add(screenParts);
		jl.setLayer(screenParts,2009);
		jf.add(p1);
		jl.setLayer(p1,2004);
		for(int i = 0;i<Sockit.numSockets;i++){
			jf.add(otherPlayers[i]);
		}
		jf.add(map);
		jl.setLayer(map,-1);

		jf.add(darknessEffect);
		jl.setLayer(darknessEffect,2008);

		// add in the objects
		for (int i = 0;i<numObjects;i++) {
			try {
				jf.add(ros[i]);
			} catch (Exception e) {System.out.println("Tried to add a bad object: " + e);}
		}

		// start the repainting thread just below
		t = new Thread(this);
		t.start();

		// start the object blocking checker thread
		obc = new ObjectBlockingChecker();

		// starting the layerer thread
		lay = new Layerer();
		lay.execute();

		// updating our loaded items really quickly
		updateLoadedData();

		jf.setVisible(true);

		Alert welcomeMessage = new Alert("Welcome to Tag!");
		addAlert(welcomeMessage);
	}
	static void changeAll(){
		// function to update components and their locations
		try{
			p1.change();
			map.change();
			darknessEffect.change();
			screenParts.change();
			menu.change((l/2)-350,50,700,500);
			plb.change((l/2)-350,50,700,500);
		}catch(Exception e){}
	}

	// as more and more menus are added to the game,
	// this will be the function that is called whenever
	// a different menu wants to appear, which will hide
	// every menu (and then the menu that wants to appear
	// will be set visible somewhere else)
	static void hideAllMenus () {
		menu.setVisible(false);
		plb.setVisible(false);
	}

	static void addAlert (Alert inpa) {
		// function for adding an alert to the queue
		for (int i = (maxAlerts-1);i>0;i--) {
			if (alerts[i-1] != null) {
				alerts[i] = alerts[i-1];
				alerts[i].fy-=(alerts[i].h+4);
				alerts[i].ny-=(alerts[i].h+4);
			}
		}
		alerts[0] = inpa;
		jf.add(alerts[0]);
		jl.setLayer(alerts[0],2010);
	}

	// made this function to update the things we change
	// based on what we load from the save file, this way
	// everything can be created first, then changed.
	// Grabbed the updating code whence these things are
	// usually updated
	static void updateLoadedData () {
		// updating the theme
		TemplateBox.updateTheme();
		// updating the music volume display
		menu.musicVolumeDisplay.setText(""+Nexus.musicVolume);
		// updating the sound effects volume display
		menu.soundEffectsVolumeDisplay.setText(""+Nexus.soundEffectsVolume);
		// updating the emote toggle display and settings
		if (toggleEmoteMode == 0) {
			p1.toggleEmote1 = false;
			p1.toggleEmote2 = false;
			menu.toggleEmoteDisplay.setText("Off");
		} else if (toggleEmoteMode == 1) {
			p1.toggleEmote1 = true;
			p1.toggleEmote2 = false;
			menu.toggleEmoteDisplay.setText("Q");
		} else if (toggleEmoteMode == 2) {
			p1.toggleEmote1 = false;
			p1.toggleEmote2 = true;
			menu.toggleEmoteDisplay.setText("E");
		} else if (toggleEmoteMode == 3) {
			p1.toggleEmote1 = true;
			p1.toggleEmote2 = true;
			menu.toggleEmoteDisplay.setText("Both");
		}
	}

	public void run(){
		// sole painting process here
		while(alive == true){
			// let's update all of our objects locations while were
			// here. The objects used to update their locations in
			// their own threads but this caused some weird painting
			for (int i = 0;i<numObjects;i++) {
				ros[i].updateLoc();
			}
			jf.repaint();
			try{t.sleep(4);}catch(Exception e){}
		}
	}
}
