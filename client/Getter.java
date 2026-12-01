class Getter implements Runnable {

	/*
	 *	This is our client's getter class!
	 *	This will get data from the server as fast
	 *	as it can and reflect that data to the player
	 * */

	Thread t;
	int tt = 1;
	boolean alive = true;
	byte[] dataToRead = new byte[Sockit.firstSectionSize + (Sockit.numItemsGetting * Sockit.numSockets)];
	Getter () {
		t = new Thread(this);
		t.start();
	}
	public void run () {
		// main thread loop
		while (alive == true) {
			if (Sockit.connected == true) {
				readInOtherPlayerData();
			}
			try {t.sleep(tt);} catch (Exception e) {}
		}
	}
	// the big reading function. basically
	// loops through the chunk of data that we
	// get from the server and applies whatever
	// changes in data that is found
	void readInOtherPlayerData(){
		if(Sockit.s.isConnected() == true && Sockit.s.isClosed() == false && Sockit.connected == true){
			// we'll use these after reading the data
			int newItValue = 0;
			int command = 0;

			// DATA READING --------------------------------------------------------------
			try {
				// read in the big server chunk sent to us
				Sockit.is.read(dataToRead);

				// apply any special things from the front end of the message
				Nexus.num = dataToRead[0];
				command = dataToRead[1];

				// then break down the rest of the message, which should be player data
				for(int i = 0;i<Sockit.numSockets;i++){
					// if it's not us were talking about
					if (i != Nexus.num) {
						// quickly convert the name into a string to send to the other player
						// (if its not a fake player that is. We'll check this by seeing
						// if the X value for the player is 1)
						String nm1;
						if ( ((dataToRead[Sockit.firstSectionSize+(i*Sockit.numItemsGetting)+1]*128) + dataToRead[Sockit.firstSectionSize+(i*Sockit.numItemsGetting)+2]) != 1 ) {
							// let's get the length of the string by counting
							// until we find a 0
							int nmlen = 0;
							for (int j = 0;j<Nexus.maxNameLength;j++) {
								if (dataToRead[Sockit.firstSectionSize+(i*Sockit.numItemsGetting)+11+j] == 0) {
									break;
								} else {
									nmlen++;
								}
							}
							// now that we know how long the name is, let's make a
							// byte array that is that long, and send that into a string!
							byte[] nm2 = new byte[nmlen];
							for (int j = 0;j<nmlen;j++) {
								nm2[j] = dataToRead[Sockit.firstSectionSize+(i*Sockit.numItemsGetting)+11+j];
							}
							nm1 = new String(nm2);
						} else {
							nm1 = "--------";
						}
						// then properly send this data into that other player
						Nexus.otherPlayers[dataToRead[Sockit.firstSectionSize+(i*Sockit.numItemsGetting)]].sendData(
							dataToRead[Sockit.firstSectionSize+(i*Sockit.numItemsGetting)],
							(dataToRead[Sockit.firstSectionSize+(i*Sockit.numItemsGetting)+1]*128) + dataToRead[Sockit.firstSectionSize+(i*Sockit.numItemsGetting)+2],
							(dataToRead[Sockit.firstSectionSize+(i*Sockit.numItemsGetting)+3]*128) + dataToRead[Sockit.firstSectionSize+(i*Sockit.numItemsGetting)+4],
							dataToRead[Sockit.firstSectionSize+(i*Sockit.numItemsGetting)+5],
							dataToRead[Sockit.firstSectionSize+(i*Sockit.numItemsGetting)+6],
							dataToRead[Sockit.firstSectionSize+(i*Sockit.numItemsGetting)+7],
							dataToRead[Sockit.firstSectionSize+(i*Sockit.numItemsGetting)+8],
							dataToRead[Sockit.firstSectionSize+(i*Sockit.numItemsGetting)+9],
							dataToRead[Sockit.firstSectionSize+(i*Sockit.numItemsGetting)+10],
							nm1
						);
					// if it is us, then put that other player out of sight. We don't want
					// to see two of ourselves!
					} else {
						Nexus.otherPlayers[dataToRead[Sockit.firstSectionSize+(i*Sockit.numItemsGetting)]].sendData(
							dataToRead[Sockit.firstSectionSize+(i*Sockit.numItemsGetting)],1,1,0,0,0,0,0,0,"--------"		
						);
						newItValue = dataToRead[Sockit.firstSectionSize+(i*Sockit.numItemsGetting)+8];
					}
				}
			} catch (Exception e) {
				System.out.println("Error when getting other player data: " + e);
				Sockit.disconnect();
			}
			// -------------------------------------------------------------------------



			// DATA PROCESSING ---------------------------------------------------------
			// now that we've received all of the data, let's do something
			// with a few of the items

			// reading in which number we are, if we're in slot
			// 0, meaning were player 1, then we're designated
			// as the host
			if (Nexus.num == 0) {
				Nexus.host = 1;
			} else {
				Nexus.host = 0;
			}

			// making the host box visible or not
			if(Nexus.host == 1 && ScreenParts.hostBox.isVisible() == false && ScreenParts.gameTimer.active == false){
				ScreenParts.hostBox.setVisible(true);
			}else if(Nexus.host == 0 && ScreenParts.hostBox.isVisible() == true && ScreenParts.gameTimer.active == false){
				ScreenParts.hostBox.setVisible(false);
			}else if(ScreenParts.hostBox.isVisible() == true && ScreenParts.gameTimer.active == true){
				ScreenParts.hostBox.setVisible(false);
			}


			// now checking if we should change to a runner or tagger
			if (ScreenParts.gameTimer.active == true) {
				// if we're not it but we're supposed to be it
				if (Nexus.p1.it == 0 && newItValue == 1) {
					ScreenParts.tagTeller.setText("Tagger: Yes");
					Nexus.p1.stunned = true;
					Nexus.p1.it = 1;
					if (ScreenParts.arrows.isVisible() == true) {
						ScreenParts.arrows.setVisible(false);
					}
					Alert newa = new Alert("You're the tagger now!");
					Nexus.addAlert(newa);
				// if we are it but are no longer meant to be it
				} else if (Nexus.p1.it == 1 && newItValue == 0) {
					ScreenParts.tagTeller.setText("Tagger: No");
					ScreenParts.coinBox.updatePoints(5);
					Nexus.p1.it = 0;
					Alert newa = new Alert("You're a runner now!");
					Nexus.addAlert(newa);
				}
			}

			// if we get a command from the server to start a game
			if(command == 1){
				if(ScreenParts.gameTimer.active == false){
					ScreenParts.gameTimer.active = true;
					for(int i = 0;i<4;i++){
						ScreenParts.buttons[i].resetAmount();
					}
				}
			}

			// loop through to see if any darkness effects are active
			Sockit.darknessActive = false;
			for (int i = 0;i<Sockit.numSockets;i++) {
				if (Nexus.otherPlayers[i].darkened == 1) {
					Sockit.darknessActive = true;
				}
			}

			// checking to see if we need to apply the darkness effect
			if (Sockit.darknessActive == true) {
				// if darkness is on, and were it
				if (Nexus.p1.it == 1) {
					if (Nexus.darknessEffect.isVisible() == false) {
						Nexus.darknessEffect.setVisible(true);
					}
				// if darkness is on, but were not it
				} else {
					if (Nexus.darknessEffect.isVisible() == true) {
						Nexus.darknessEffect.setVisible(false);
					}
				}
			// if darkness isn't on, then turn it off for sure
			} else {
				if (Nexus.darknessEffect.isVisible() == true) {
					Nexus.darknessEffect.setVisible(false);
				}
			}
			// -------------------------------------------------------------------------
		}else{System.out.println("No longer can read in other player data, socket is closed.");}
	}
}
