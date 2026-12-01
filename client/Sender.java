class Sender implements Runnable {

	/*
	 *	This is the sender class! A dedicated
	 *	thread for sending our data to the server.
	 * */

	Thread t;
	int tt = 10;
	boolean alive = true;
	byte[] dataToSend = new byte[Sockit.numItemsSending];
	Sender() {
		t = new Thread(this);
		t.start();
	}
	public void run () {
		// main thread loop
		while (alive == true) {
			if (Sockit.connected == true) {
				sendClientData();
			}
			try {t.sleep(tt);} catch (Exception e) {}
		}
	}
	// the sending function! Basically compiles our important data
	// into one chunk to send to the server
	void sendClientData(){
		try{
			dataToSend[0] = (byte) (Nexus.relx/128);
			dataToSend[1] = (byte) (Nexus.relx%128);
			dataToSend[2] = (byte) (Nexus.rely/128);
			dataToSend[3] = (byte) (Nexus.rely%128);
			dataToSend[4] = (byte) Nexus.skin;
			dataToSend[5] = (byte) Nexus.p1.anim;
			dataToSend[6] = (byte) Nexus.p1.anim2;
			dataToSend[7] = (byte) Nexus.p1.darkened;
			dataToSend[8] = (byte) Nexus.currentlyPlaying;
			dataToSend[9] = (byte) Sockit.specialCommand;
			// sending if we're invisible or not
			if (Nexus.skin == Nexus.numSkins) {
				dataToSend[10] = (byte) 1;
			} else {
				dataToSend[10] = (byte) 0;
			}

			// now we need to send our name! We'll break this into bytes
			// and send them over that way with this package were building
			byte[] nm1 = Nexus.name.getBytes();
			// now to fill in the rest of the bytes of the package with
			// our name
			for (int i = 0;i<Nexus.name.length();i++) {
				dataToSend[i+11] = nm1[i];
			}
			// if our name isn't the maximum length, fill the rest with 0s
			for (int i = 0;i<Nexus.maxNameLength-Nexus.name.length();i++) {
				dataToSend[i+11+Nexus.name.length()] = 0;
			}

			// then send it all to the server!
			Sockit.os.write(dataToSend);

			// if we sent a special command this time around, then reset the variable
			if(Sockit.specialCommand != 0){
				Sockit.specialCommand = 0;
			}
		}catch(Exception e){
			System.out.println("Found an error when sending client data: " + e);
			Sockit.disconnect();
		}
	}
}
