import javax.swing.SwingWorker;

// this is our layerer class! This will do the job of
// layering all of the objects and other players as
// the main player travels up and down, essentially placing
// objects either in front of or behind the player. This was
// created because I began to see problems with layer changing
// when it was on a thread that I created, and so after some
// research I found that Java prefers all swing related functions
// to be done in their threads

class Layerer extends SwingWorker<String, Object> {
	boolean alive = true;
	String deathStatement = "Layerer thread finished.";
	@Override
	public String doInBackground () {
		// here's where our layering code is now!
		// we'll have a section for re-layering the
		// relative objects as well as the other players,
		// and even us as the player

		// layering the relative objects, only has to be done
		// once (for now! If we ever animate or move relative objects,
		// we may have to add this for loop into the while loop below
		// like we did for the other players)
		for (int i = 0;i<Nexus.numObjects;i++) {
			if (Nexus.ros[i].alwaysOnTop == false) {
				try {
					Nexus.jl.setLayer(Nexus.ros[i],Nexus.landImageHeight + (-1 * (Nexus.ros[i].gy-Nexus.ros[i].gh+Nexus.landImageHeight/2)));
				} catch (Exception e) {System.out.println("Layering issue: " + e);}
			} else {
				try {
					Nexus.jl.setLayer(Nexus.ros[i],Nexus.landImageHeight+Nexus.size);
				} catch (Exception e) {System.out.println("Layering issue: " + e);}
			}
		}

		while (alive == true) {
			// re-layering other players. They move so their layers have to
			// be updated constantly (or at least in a very quick manner)
			
			for (int i = 0;i<Sockit.numSockets;i++) {
				if(Nexus.otherPlayers[i].x != 1 && Nexus.otherPlayers[i].y != 1){
					try {
						Nexus.jl.setLayer(Nexus.otherPlayers[i],Nexus.landImageHeight + (-1 * (Nexus.otherPlayers[i].y-(Nexus.otherPlayers[i].s/2))),0);
					} catch (Exception e) {System.out.println("Layering issue: " + e);}
				}
			}

			// re-layering the actual player. I added the third
			// parameter to the set layer function for the other players
			// and our actual player so that whenever they update their layers,
			// they're placed in the front of the queue for that layer, thus
			// appearing on top even if there is something else in the same layer.
			// it's important that we put the player last so that even if,
			// somehow, any/some objects and/or other players are in the same layer
			// as the player, then we will appear on top!
			Nexus.jl.setLayer(Nexus.p1,Nexus.landImageHeight + (-1 * (Nexus.rely-(Nexus.size/2))),0);


			try{Thread.sleep(2);}catch(Exception e){}
		}
		return deathStatement;
	}
}