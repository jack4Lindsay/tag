import java.net.Socket;
import java.io.OutputStream;
import java.io.InputStream;
class Sockit {

	/*
		This is the main socket class!
		Here we handle connecting and
		disconnecting from the server.
		I named it Sockit so it
		woudln't conflict with Java's built-in
		Socket class
	*/

	static Socket s;
	// IMPORTANT! This number determines how many people can
	// join a game. If you change this here, change it in the server
	// code as well so they match. The number is just a random choice,
	// I haven't tested in different environments to see what is reasonable
	// yet, so I just chose 16 for now
	static int numSockets = 16;
	static int specialCommand = 0;
	static String ip = "";
	// the port I use
	int port = 44440;
	boolean active = false;
	static InputStream is;
	static OutputStream os;
	static boolean connected = false;
	// careful - this has to be the same on client and server!
	static int firstSectionSize = 8;
	static int numItemsSending = 23;
	static int numItemsGetting = 23;
	byte[] dataToSend = new byte[numItemsSending];
	static boolean darknessActive = false;
	Sender sender;
	Getter getter;
	Sockit(){
		// setting up our sender and getter
		sender = new Sender();
		getter = new Getter();
	}
	// the disconnect function. We use this in the getter and sender
	// classes so I've made it static
	public static void disconnect () {
		if (connected == true) {
			connected = false;
			// have to make sure we know we're not playing anymore!
			// this triggers events in the GameTimerBox class
			Nexus.currentlyPlaying = 0;
			try{
				// make sure to update this if we change how much we send to the server!
				// it should be as long as numItemsSending above
				byte[] dataToSend = {0,1,0,1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0};
				os.write(dataToSend);
				is.read();
				s.close();
				System.out.println("Socket closed.");
			}catch(Exception e){System.out.println("Error closing socket: " + e);}
			try{
				is.close();
				System.out.println("input stream closed.");
			}catch(Exception e){System.out.println("Error closing input stream: " + e);}
			try{
				os.close();
				System.out.println("output stream closed.");
			}catch(Exception e){System.out.println("Error closing output stream: " + e);}
			// since were disconnecting, let's clear
			// all of the other players
			for(int i = 0;i<numSockets;i++){
				Nexus.otherPlayers[i].sendData(i,1,1,0,0,0,0,0,0,"--------");
			}
			s = null;
			System.out.println("Disconnected.");
			Alert newa = new Alert("Disconnected from " + ip);
			Nexus.addAlert(newa);
			// also hide the host box. If we were the host it would be visible
			ScreenParts.hostBox.setVisible(false);
		}
	}
	// the connect function. This lets us know that we connected
	// and that we can begin sending and getting data
	public void connect (String inpIP) {
		if (s != null) {
			disconnect();
		}
		Alert newa1 = new Alert("Connecting to " + inpIP + "...");
		Nexus.addAlert(newa1);
		System.out.println("Attempting to connect to " + inpIP + " on port " + port + "...");
		try{
			// since we're connecting, let's make a new socket connection
			s = new Socket(inpIP,port);
			// make sure we enable this variable of the socket - this makes
			// sure that our packets go out as we design them, rather than
			// it trying to smush them all together into one big package
			s.setTcpNoDelay(true);
			System.out.println("Connection successful.\n");
			Alert newa2 = new Alert("Connected!");
			Nexus.addAlert(newa2);
			ip = inpIP;
			Nexus.ip = inpIP;
			is = s.getInputStream();
			os = s.getOutputStream();
			connected = true;
		}catch(Exception e){
			System.out.println("Error connecting to server: " + e);
			Alert newa3 = new Alert("Could not connect to " + inpIP);
			Nexus.addAlert(newa3);
		}
	}
}
