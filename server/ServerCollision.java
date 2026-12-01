class ServerCollision implements Runnable{

	/*
	This is the collision class!

	The function checkForCollision() tallies up all of
	the collisions is has every loop. For example, if
	the player is in contact with two players, it will
	count numCollisions as 2, and collided will be set
	to true. 

	The tagger info can be exchanged ONLY IF 
	the value of collided is false. This makes sure that
	only on the first encounter with someone can the
	tagging be transferred. Or in other words, if the
	tagger is already collided with something, then it 
	cannot transfer its tagging ability. If it could
	do this, then the person getting the tagging ability
	would immediately tag the other person back, and then 
	they would tag them back, and then again, again, etc. 
	This ensures that once the tagger collides with someone,
	they both detect collision and the tagging is only
	transferred once.
	*/

	Thread t;
	int tt = 2;
	boolean alive = true;
	int numCollisions = 0;
	boolean collided = false;
	// some variables that look at the size of a character
	int si = 64;
	// along with the threshold that creates a smaller tagging square.
	// This threshold is added to the lower x and y values and subtracted
	// from the higher x and y valeus during calculations of collision,
	// so as to make the collision squares smaller and more precise.
	int thr = 8;
	int currTagger = 0;
	ServerCollision(){
		System.out.println("\nCollision detection activated.");
		t = new Thread(this);
		t.start();
	}
	public void run(){
		while(alive == true){
			// adding this conditional in here so we have a cooldown
			// when tagging has taken place. This is set to match
			// the stun time of the tagger at 5 seconds
			if (collided == false) {
				checkForCollision();
			} else {
				try{t.sleep(5000);}catch(Exception e){}
				collided = false;
			}
			try{t.sleep(tt);}catch(Exception e){}
		}
		System.out.println("Collision detection shutdown.");
	}
	void shutdown () {
		alive = false;
	}
	void checkForCollision(){
		numCollisions = 0;
		// finding the tagger amongst the sockets
		for (int i = 0;i<Server.sockman.numSockets;i++) {
			if (Server.sockman.clientItValue[i] == 1) {
				currTagger = i;
			}
		}
		// detecting collision! This gets nasty
		for(int i = 0;i<Server.sockman.numConnections;i++){
			// if the current socket is valid, and we're not trying to tag the tagger
			if(Server.sockman.sockets[i] != null && i != currTagger){
				// if the Xs line up
				if((Server.sockman.clientDatax[i]+thr <= Server.sockman.clientDatax[currTagger]+si-thr && Server.sockman.clientDatax[i]+thr >= Server.sockman.clientDatax[currTagger]+thr) || 
					(Server.sockman.clientDatax[i]+si-thr <= Server.sockman.clientDatax[currTagger]+si-thr && Server.sockman.clientDatax[i]+si-thr >= Server.sockman.clientDatax[currTagger]+thr)){
					// if the Ys line up
					if((Server.sockman.clientDatay[i]+thr <= Server.sockman.clientDatay[currTagger]+si-thr && Server.sockman.clientDatay[i]+thr >= Server.sockman.clientDatay[currTagger]+thr) || 
						(Server.sockman.clientDatay[i]+si-thr <= Server.sockman.clientDatay[currTagger]+si-thr && Server.sockman.clientDatay[i]+si-thr >= Server.sockman.clientDatay[currTagger]+thr)){
						// if the other player is visible and they're currently playing
						if (Server.sockman.clientInvisibleValue[i] == 0 && Server.sockman.clientCurrentlyPlayingValue[i] == 1) {
							if(collided == false){
								Server.sockman.clientItValue[i] = 1;
								Server.sockman.clientItValue[currTagger] = 0;
								numCollisions++;
								break;
							} else {
								numCollisions++;
							}
						}
					}
				}
			}
		}
		if(numCollisions > 0){
			collided = true;
		}else{
			collided = false;
		}
	}
}
