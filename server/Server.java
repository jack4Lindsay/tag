import java.util.Random;
class Server implements Runnable{
	/* 

	This class serves as the server, in which the
	class Accepter variable is the main portion of it, along
	with the command prompt for shutting the server down, for listing
	current sockets, closing a specific socket, and
	selecting a tagger at random and starting the game.

	The server transfers the sockets that it accepts to
	the socket manager, so that whenever the server
	is accepting (accept()) a connection the transfer
	of data between clients is not interrupted for a
	new connection.

	The server also establishes a random seed that is
	passed on to each client as they connect to it,
	which is then applied to the formation of the
	objects in each client's world, making it so that
	each client is seeing the same thing. 

	*/

	Thread t;
	int tt = 100;
	boolean alive = true;
	static ServerAccepter accepter;
	static int port = 44440;
	int command = 0;
	static ServerSocketManager sockman;
	Random r = new Random();
	static ServerCollision collision;
	Server(){
		// making the serversocket in the accepter
		// class to accept incoming connections

		accepter = new ServerAccepter(port);

		// Creation of the socket Manager

		sockman = new ServerSocketManager();

		// Starting the collision checking thread

		collision = new ServerCollision();

		// Starting the thread

		start();
	}
	void shutdown(){
		// Closing the server socket, if it is not already closed

		accepter.shutdown();

		// disabling the while loop in the socket manager's thread

		sockman.shutdown();

		// Turning off collision detection

		collision.shutdown();

		alive = false;
	}
	void start(){
		// Start function, used to start the thread

		if(t == null){
			t = new Thread(this);
			t.start();
			System.out.println("Server thread started.\n");
		}
	}
	public void run(){
		// Thread run function, basis of command prompting for the server

		System.out.print("\nCommands:\n\t1: Shut the server down\n\t2: List current sockets\n\t3: Close a specific socket\n\t4: Start a game with a randomly chosen tagger\n\t5: Show command list\n\n");
		while(alive == true){
			try{
				System.out.print("\n>>>> ");
				command = System.in.read();
				if(command == 49){
					shutdown();
				}else if(command == 50){
					// Listing all current sockets. If there is no information on a socket, it is said to be null

					System.out.println("\nConnections: " + sockman.numConnections + "\n");
					for(int i = 0;i<sockman.numSockets;i++){
						try{
							System.out.println("\tSocket #" + (i+1) + ": " + sockman.sockets[i].getInetAddress());
						}catch(Exception e){System.out.println("Socket #" + (i+1) + ": null");}
					}

					System.in.skip(2);

				}else if(command == 51){
					// Command to close any specific socket

					// Getting rid of the data from pressing enter

					System.in.skip(2);

					System.out.print("\nPlease specify which socket to close.\nPlease type any number from 1-" + sockman.numSockets + ": ");
					int closedSocketNum = System.in.read() - 49;
					try{
						sockman.sockets[closedSocketNum].close();
						System.out.println("Socket #" + (closedSocketNum+1) + " closed.");
					}catch(Exception e){System.out.println("\nCould not close socket #" + (closedSocketNum+1) + ": " + e);}

					System.in.skip(2);
				}else if(command == 52){
					// Triggers the events of making one person the tagger and starting the game
					if(sockman.numConnections > 1){
						sockman.startGame = 1;
						System.out.println("\nBegin!\n");
					}else{System.out.println("\nNot enough players to start a game.");}

					System.in.skip(2);
				}else if(command == 53){
					System.out.print("\n\nCommands:\n\t1: Shut the server down\n\t2: List current sockets\n\t3: Close a specific socket\n\t4: Start a game with a randomly chosen tagger\n\t5: Show command list\n\n");
					System.in.skip(2);
				}
			}catch(Exception e){}
			try{t.sleep(tt);}catch(Exception e){}
		}
		System.out.println("\nThread finished, server successfully shutdown.");
	}
}
