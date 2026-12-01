/*
	Here's a small thread for checking if
	any objects are blocking us! It's just going
	to check very often
*/
class ObjectBlockingChecker implements Runnable{
	Thread t;
	boolean alive = true;
	// making some variables here - these will change
	// based on the object's checking functions below
	// rather than the player's blocked booleans
	// changing directly from them. This way, as we check
	// each object, the player's blocked values won't change
	// (it was weird before)
	static int blockedTop = 0, blockedLeft = 0, blockedBottom = 0, blockedRight = 0;
	// little constructor to kick things off
	public ObjectBlockingChecker () {
		t = new Thread(this);
		t.start();
	}
	public void run(){
		// now we'll check each object and see if 
		// any of them are blocking!
		while(alive == true){
			// first reset all of the blocked values
			blockedTop = 0;
			blockedLeft = 0;
			blockedBottom = 0;
			blockedRight = 0;
			for (int i = 0;i<Nexus.numObjects;i++) {
				Nexus.ros[i].checkBoundaries();
			}
			// now to update the player's blocked values
			// based on the results of the checking functions

			// updating blocked top
			if (blockedTop > 0) {
				Nexus.p1.blockedTop = true;
			} else {
				Nexus.p1.blockedTop = false;
			}
			// updating blocked left
			if (blockedLeft > 0) {
				Nexus.p1.blockedLeft = true;
			} else {
				Nexus.p1.blockedLeft = false;
			}
			// updating blocked bottom
			if (blockedBottom > 0) {
				Nexus.p1.blockedBottom = true;
			} else {
				Nexus.p1.blockedBottom = false;
			}
			// updating blocked right
			if (blockedRight > 0) {
				Nexus.p1.blockedRight = true;
			} else {
				Nexus.p1.blockedRight = false;
			}
			try{t.sleep(1);}catch(Exception e){}
		}
	}
}
