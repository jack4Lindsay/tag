import java.net.Socket;
import java.io.OutputStream;
import java.net.SocketException;

class ServerSender implements Runnable {
	/*
		This class serves as the sender of
		information to a specified player.
		This class is given a number in its
		constructor to tell it which player
		its sending data to, if the socket
		for that player is not null that is
	*/

	Thread t;
	int tt = 10;
	boolean alive = true;
	int num = 0;
	OutputStream os;
	// these have to be the same on the client and server side!
	int firstSectionSize = 8;
	int numItemsSending = 23;
	byte[] dataToSend = new byte[firstSectionSize + (numItemsSending * Server.sockman.numSockets)];
	ServerSender(int inpNum) {
		num = inpNum;
		// let's make the first special section all 0s at first
		for (int i = 0;i<firstSectionSize;i++) {
			dataToSend[i] = 0;
		}
		if (t == null) {
			t = new Thread(this);
			t.start();
		}
	}
	public void run () {
		while (alive == true) {
			if (
			Server.sockman.sockets[num] != null && 
			Server.sockman.sockets[num].isConnected() == true &&
			Server.sockman.sockets[num].isClosed() == false
			) {
				try {
					if (os == null) {
						os = Server.sockman.sockets[num].getOutputStream();
					}

					// set the first special section of the big message we'll send!
					dataToSend[0] = (byte) num;
					dataToSend[1] = (byte) Server.sockman.clientCommands[num];



					// now to fill in the rest of the message with other player data
					for (int i = 0;i<Server.sockman.numSockets;i++) {
						// if the data we want to send represents a valid player
						if (
						Server.sockman.sockets[i] != null &&
						Server.sockman.sockets[i].isConnected() == true &&
						Server.sockman.sockets[i].isClosed() == false
						) {
							dataToSend[firstSectionSize+(i*numItemsSending)] = (byte) i;
							dataToSend[firstSectionSize+(i*numItemsSending)+1] = (byte) (Server.sockman.clientDatax[i]/128);
							dataToSend[firstSectionSize+(i*numItemsSending)+2] = (byte) (Server.sockman.clientDatax[i]%128);
							dataToSend[firstSectionSize+(i*numItemsSending)+3] = (byte) (Server.sockman.clientDatay[i]/128);
							dataToSend[firstSectionSize+(i*numItemsSending)+4] = (byte) (Server.sockman.clientDatay[i]%128);
							dataToSend[firstSectionSize+(i*numItemsSending)+5] = (byte) Server.sockman.clientSkin[i];
							dataToSend[firstSectionSize+(i*numItemsSending)+6] = (byte) Server.sockman.clientAnim[i];
							dataToSend[firstSectionSize+(i*numItemsSending)+7] = (byte) Server.sockman.clientAnim2[i];
							dataToSend[firstSectionSize+(i*numItemsSending)+8] = (byte) Server.sockman.clientItValue[i];
							dataToSend[firstSectionSize+(i*numItemsSending)+9] = (byte) Server.sockman.clientMistValue[i];
							dataToSend[firstSectionSize+(i*numItemsSending)+10] = (byte) Server.sockman.clientCurrentlyPlayingValue[i];
							for (int j = 0;j<Server.sockman.maxNameLength;j++) {
								dataToSend[firstSectionSize+(i*numItemsSending)+11+j] = (byte) Server.sockman.clientNames[i][j];
							}
						// if its not a valid player
						} else {
							dataToSend[firstSectionSize+(i*numItemsSending)] = (byte) i;
							dataToSend[firstSectionSize+(i*numItemsSending)+1] = 0;
							dataToSend[firstSectionSize+(i*numItemsSending)+2] = 1;
							dataToSend[firstSectionSize+(i*numItemsSending)+3] = 0;
							dataToSend[firstSectionSize+(i*numItemsSending)+4] = 1;
							dataToSend[firstSectionSize+(i*numItemsSending)+5] = 0;
							dataToSend[firstSectionSize+(i*numItemsSending)+6] = 0;
							dataToSend[firstSectionSize+(i*numItemsSending)+7] = 0;
							dataToSend[firstSectionSize+(i*numItemsSending)+8] = 0;
							dataToSend[firstSectionSize+(i*numItemsSending)+9] = 0;
							dataToSend[firstSectionSize+(i*numItemsSending)+10] = 0;
							for (int j = 0;j<Server.sockman.maxNameLength;j++) {
								dataToSend[firstSectionSize+(i*numItemsSending)+11+j] = 0;
							}
						}
					}
					os.write(dataToSend);
					if (Server.sockman.clientCommands[num] == 1) {
						Server.sockman.clientCommands[num] = 0;
					}
				} catch (Exception se) {
					try {
						os.close();
					} catch (Exception e) {}
					os = null;
					System.out.println("Sender for player #" + (num+1) + " has stopped sending data.");
				}
			} else {
				if (os != null) {
					os = null;
				}
			}
			try {t.sleep(tt);} catch (Exception e) {}
		}
		clean();
	}
	void clean () {
		try {os.close();} catch (Exception e) {}
		System.out.println("Socket Data Sender #" + (num+1) + " cleaned.");
	}
}
