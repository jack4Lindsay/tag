import java.io.OutputStream;
import java.io.InputStream;
import java.net.SocketException;
/*
	This is the server data-getter class!
	This will attach to one of the sockets
	and constantly read from it
*/
class ServerGetter implements Runnable{
	Thread t;
	int tt = 1;
	boolean alive = true;
	int num = 0;
	InputStream is;
	OutputStream os;
	int dataMult = 0, dataLeft = 0, specialCommand = 0;
	// careful - this has to be the same amount as the client!
	int numItemsGetting = 23;
	byte[] dataToRead = new byte[numItemsGetting];
	ServerGetter(int inpNum){
		num = inpNum;
		start();
	}
	void start(){if(t == null){t = new Thread(Server.sockman.gs,this);t.start();}}
	public void run(){
		while(alive == true){
			getNewDataFromSocket();
			try{t.sleep(tt);}catch(Exception e){}
		}
		clean();
	}
	void getNewDataFromSocket(){
		if(Server.sockman.sockets[num] != null && Server.sockman.sockets[num].isConnected() == true && Server.sockman.sockets[num].isClosed() == false){
			try{
				if (is == null) {
					is = Server.sockman.sockets[num].getInputStream();
				}
				is.read(dataToRead);
				dataMult = dataToRead[0];
				dataLeft = dataToRead[1];
				Server.sockman.clientDatax[num] = (dataMult*128) + dataLeft;
				dataMult = dataToRead[2];
				dataLeft = dataToRead[3];
				Server.sockman.clientDatay[num] = (dataMult*128) + dataLeft;
				Server.sockman.clientSkin[num] = dataToRead[4];
				Server.sockman.clientAnim[num] = dataToRead[5];
				Server.sockman.clientAnim2[num] = dataToRead[6];
				Server.sockman.clientMistValue[num] = dataToRead[7];
				Server.sockman.clientCurrentlyPlayingValue[num] = dataToRead[8];
				specialCommand = dataToRead[9];
				Server.sockman.clientInvisibleValue[num] = dataToRead[10];
				// now we have to intake the name of the player!
				for (int i = 0;i<Server.sockman.maxNameLength;i++) {
					Server.sockman.clientNames[num][i] = dataToRead[i+11];
				}
				// if they send a special command to start the game
				if(specialCommand == 4){
					Server.sockman.startGame = 1;
				}
				// if after intaking their information we find that
				// they've properly disconnected, then disconnect
				// on our side, and make sure that their slot is
				// no longer the tagger
				if(Server.sockman.clientDatax[num] == 1 || Server.sockman.clientDatay[num] == 1){
					os = Server.sockman.sockets[num].getOutputStream();
					os.write(0);
					Server.sockman.sockets[num].close();
					is.close();
					is = null;
					Server.sockman.clientItValue[num] = 0;
					System.out.println("\nSocket #" + (num+1) + " has been closed.\n\n>>>> ");
				}
			}catch(SocketException se){
				try{
					is.close();
				}catch(Exception e){}
				is = null;
				System.out.println("\nSocket #" + (num+1) + " closed due to a socket exception error.");
			}catch(Exception e){System.out.println(e);}
		} else {
			if (is != null) {
				is = null;
			}
		}
	}
	void clean(){
		try{is.close();}catch(Exception e){}
		try{os.close();}catch(Exception e){}
		System.out.println("Socket Data Getter #" + (num+1) + " cleaned.");
	}
}
