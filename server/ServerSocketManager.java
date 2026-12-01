import java.net.Socket;
import java.io.OutputStream;
import java.io.InputStream;
import java.util.Random;
class ServerSocketManager implements Runnable{
	/* 

	This class manages the connections from all
	of the clients connected to it. It has an array
	for the clients's x and y coordinate values,
	the value of the skin that each client is using,
	and the animation step that each client is at,
       	along with a few more values.	

	*/

	Thread t;
	int tt = 1000;
	boolean alive = true;
	// IMPORTANT!! This numSockets variable is used to determine
	// the number of connections the server can have. If this is
	// changed, change it in the client code as well!
	int numSockets = 16, numConnections = 0;
	Socket[] sockets = new Socket[numSockets];
	// all of the arrays that will hold our players's data
	int[] clientDatax = new int[numSockets];
	int[] clientDatay = new int[numSockets];
	int[] clientSkin = new int[numSockets];
	int[] clientAnim = new int[numSockets];
	int[] clientAnim2 = new int[numSockets];
	int[] clientItValue = new int[numSockets];
	int[] clientMistValue = new int[numSockets];
	int[] clientCommands = new int[numSockets];
	int[] clientCurrentlyPlayingValue = new int[numSockets];
	int[] clientInvisibleValue = new int[numSockets];
	// now for the players's names. Make sure to change this
	// maximum variable on both the client and server!
	int maxNameLength = 12;
	int[][] clientNames = new int[numSockets][maxNameLength];
	// setting up a thread group
	ThreadGroup gs = new ThreadGroup("Socket Data Getters");
	// setting up the senders and getters
	ServerGetter[] getters = new ServerGetter[numSockets];
	ServerSender[] senders = new ServerSender[numSockets];
	Random r = new Random();
	int startGame = 0;
	ServerSocketManager(){
		System.out.println("\nSocket Manager started.");
		// first let's set the arrays of client data
		// to their defaults
		for(int i = 0;i<numSockets;i++){
			clientDatax[i] = 1;
			clientDatay[i] = 1;
			clientSkin[i] = 0;
			clientAnim[i] = 0;
			clientAnim2[i] = 0;
			clientItValue[i] = 0;
			clientMistValue[i] = 0;
			clientCommands[i] = 0;
			clientCurrentlyPlayingValue[i] = 0;
			clientInvisibleValue[i] = 0;
		}
		start();
	}
	void shutdown(){
		alive = false;
	}
	void start(){

		if(t == null){
			t = new Thread(this);
			t.start();
			System.out.println("Socket Manager active, beginning data transfers.\n");
		}
	}
	public void run(){
		// creating the senders and getters of data
		// before we start our main loop. There is
		// one getter and one sender per player slot,
		// so there is a dedicated thread for getting
		// and for sending data to each client
		for(int i = 0;i<numSockets;i++){
			getters[i] = new ServerGetter(i);
			senders[i] = new ServerSender(i);
		}
		// main thread loop
		while(alive == true){
			// checking for dead sockets
			checkForDeadSockets();
			// if the game is to be started
			if(startGame == 1){
				// if we have enough people
				if(numConnections > 1){
					// randomly assign the tagger
					int tagger = r.nextInt(numConnections);
					for (int i = 0;i<numSockets;i++) {
						if (i == tagger) {
							clientItValue[i] = 1;
						} else {
							clientItValue[i] = 0;
						}
					}
					for(int i = 0;i<numConnections;i++){
						clientCommands[i] = 1;
					}
					System.out.println("\nThe tagger selected is player #" + (tagger+1) + ". Begin!\n\n>>>>");
				}else{System.out.println("\nNot enough players to start a game.\n\n>>>>");}
				startGame = 0;
			}
			try{t.sleep(tt);}catch(Exception e){}
		}
		clean();
	}
	// function for checking for dead sockets. This is crucial because
	// once a connection has died we need to close it so another player
	// can potentially fill that spot
	void checkForDeadSockets(){
		for(int i = 0;i<numSockets;i++){
			if(sockets[i] != null){
				if(sockets[i].isClosed() == true){
					System.out.print("\nDead socket found.\n\n>>>> ");
					sockets[i] = null;
					numConnections--;
				}
			}
		}
		// if we have no one in the lobby anymore, let's clean up
		// our arrays just in case
		if(numConnections == 0){
			for(int i = 0;i<numSockets;i++){
				clientDatax[i] = 1;
				clientDatay[i] = 1;
				clientSkin[i] = 0;
				clientAnim[i] = 0;
				clientAnim2[i] = 0;
				clientItValue[i] = 0;
				clientMistValue[i] = 0;
				clientCommands[i] = 0;
				clientCurrentlyPlayingValue[i] = 0;
				clientInvisibleValue[i] = 0;
			}
		}
	}
	// cleaning it all up when we're finished
	void clean(){
		try{
			for(int i = 0;i<numSockets;i++){
				if(sockets[i] != null){
					sockets[i].close();
				}
			}
		}catch(Exception e){System.out.println("Error closing sockets: " + e);}
		try{
			for(int i = 0;i<numSockets;i++){
				if(getters[i] != null){
					getters[i].alive = false;
				}
				if (senders[i] != null) {
					senders[i].alive = false;
				}
			}
		}catch(Exception e){System.out.println("Error closing socket data getters: " + e);}
		System.out.println("Socket manager cleaned.\n");
	}
}
