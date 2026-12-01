import java.net.ServerSocket;
import java.net.Socket;
class ServerAccepter implements Runnable{
	/*
	 *	Our accepter class! This will
	 *	accept connections and pass the sockets on
	 *	to our socket manager
	 * */
	Thread t;
	int tt = 1;
	boolean alive = true;
	ServerSocket ss;
	int port = 0;
	ServerAccepter(int inpPort){
		port = inpPort;
		try{
			// setting up the server socket
			ss = new ServerSocket(port);
			ss.setSoTimeout(5000);
			System.out.println("\nServer socket created on port " + port);
			System.out.println("");
		}catch(Exception e){System.out.println("Error starting server socket: " + e);}
		start();
	}
	// clean shutdown function
	void shutdown(){
		try{
			ss.close();
			System.out.println("\nServer socket closed.");
		}catch(Exception e){System.out.println("Error closing server socket: " + e);}
		alive = false;
		System.out.println("Accepter cleaned.\n");
	}
	// starting the thread
	void start(){if(t == null){t = new Thread(this);t.start();}}
	public void run(){
		// main thread loop
		while(alive == true){
			try{
				// if we still have room to add people to the lobby
				if(Server.sockman.numConnections < Server.sockman.numSockets){
					// finding the first available (null) socket
					// and assigning the new connection to it
					int newSocketNum = 0;
					for (int i = 0;i<Server.sockman.numSockets;i++) {
						if (Server.sockman.sockets[i] == null) {
							// if we do not accept any sockets, then
							// ss.accept() will throw an error,
							// and we will skip the rest of the processing
							// in this try chunk
							Server.sockman.sockets[i] = ss.accept();
							// make sure to set this variable right when it's created - 
							// this will make it so that packets go out as we design them,
							// rather than it performing this "Nagles Algorithm". While
							// it may be efficient, we want our stuff going out a certain way!
							Server.sockman.sockets[i].setTcpNoDelay(true);
							System.out.println("\nNew connection being assigned to socket #" + (i+1));
							newSocketNum = i;
							break;
						}
					}
					// make sure we tell the socket manager we
					// have one more connection in play
					Server.sockman.numConnections++;
					System.out.print("Socket successfully transferred to socket manager.\n\n>>>> ");
				}
			}catch(Exception e){}
			try{t.sleep(tt);}catch(Exception e){}
		}
	}
}
