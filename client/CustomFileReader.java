import java.io.FileInputStream;
import java.io.File;
import javax.imageio.ImageIO;
import java.io.FilePermission;
/*
	Our custom file reader class! This will
	read our custom file (if there is one) and
	add the items into the game. if there is no
	custom data, then it loads our defaults
*/
class CustomFileReader{
	FileInputStream fiso, fis;
	File custom, fs, fo, fl;
	int version = 0;
	int numObjects = 0, currObject = 0;
	// got this code from the FileTalker class
	String dirToLookIn = System.getProperty("user.home")+"\\tag";
	// needed to make this permissions object because it was being weird
	FilePermission fp = new FilePermission(dirToLookIn+"\\-","read,write");
	CustomFileReader(){
		// also from FileTalker
		// making the dir if we don't have it already
		File makeLookDir = new File(dirToLookIn);
		makeLookDir.mkdir();
		// making the actual save file
		custom = new File(dirToLookIn+"\\custom.tag");
		if (custom.exists() == true) {
			System.out.println("\nCustom data file found!");
			loadCustomData();
		} else {
			System.out.println("Custom data file custom.tag not found, skipping custom loading");
			loadDefaultObjectData();
		}
	}
	void loadCustomData () {
		// function for loading in the custom data

		// First try to count how many objects there may be, including the bad lines
		try {
			fiso = new FileInputStream(custom);
			int curr = fiso.read();
			while (curr != 50 && curr != -1) {
				// if the first character of a line is c
				if (curr == 99) {
					// then if the next character is an o
					curr = fiso.read();
					if (curr == 111) {
						numObjects++;
					}
				}
				// In any case, skip the rest of the characters to get to the next line
				while (curr != 10 && curr != 13 && curr != -1) {
					curr = fiso.read();
				}
				// then skip characters until we get to the next valid one
				while (curr < 48 && curr != -1) {
					curr = fiso.read();
				}
			}
			// Now that we've reached the end of the file, set the custom objects array
			System.out.println("Number of potential custom objects found: " + numObjects);
			// if we find custom objects, then set everything up with those
			if (numObjects != 0) {
				Nexus.ros = new RelativeObject[numObjects];
			// if we don't, then make the default objects
			} else {
				loadDefaultObjectData();
			}
		} catch (Exception e) {System.out.println("Error when counting objects in custom file: " + e);}

		try {fiso.close();} catch (Exception e) {}

		boolean foundSkins = false, foundObjects = false, foundLand = false;
		try {
			fis = new FileInputStream(custom);
			int inputVersion = fis.read()-48;
			// version based loading
			if (inputVersion == 0) {
				int curr = fis.read();
				// wait until we get to the first line
				while (curr < 48) {
					curr = fis.read();
				}
				// while the first item of a line is not 2, and
				// we haven't reached the end of the file
				while (curr != 50 && curr != -1) {
					// a is 97
					// if we find an f its a file line
					if (curr == 102) {
						int fileType = fis.read();
						curr = fis.read();
						// go until we get to the start of the file's path
						while (curr < 46) {
							curr = fis.read();
						}
						String customFileName = "", changer = "";
						// get the file's path
						while (curr != 10 && curr != 13) {
							Integer bv = curr;
							byte[] by = {bv.byteValue()};
							changer = new String(by);
							customFileName = customFileName.concat(changer);
							curr = fis.read();
						}
						try {
							// different file situations: land, objects, or skins
							if (fileType == 108) {
								fl = new File(customFileName);
								if (fl.exists() == true) {
									foundLand = true;
									System.out.println("Custom land file loaded.");
								} else {System.out.println("Custom land file " + customFileName + " does not exist.");}
							} else if (fileType == 111) {
								fo = new File(customFileName);
								if (fo.exists() == true) {
									foundObjects = true;
									System.out.println("Custom objects file loaded.");
								} else {System.out.println("Custom objects file " + customFileName + " does not exist.");}
							} else if (fileType == 115) {
								fs = new File(customFileName);
								if (fs.exists() == true) {
									foundSkins = true;
									System.out.println("Custom skins file loaded.");
								} else {System.out.println("Custom skins file " + customFileName + " does not exist.");}
							} else {
								System.out.println("Unknown custom file type, skipping this line...");
							}
						} catch (Exception e) {System.out.println("Error when trying to find custom file: " + e);}
					} else if (curr == 99) {
						// if we find a c its a custom item, either
						// a skin or an object
						curr = fis.read();
						if (curr == 115) {
							// custom skin
							if (foundSkins == true) {
								curr = fis.read();
								while (curr < 48) {
									curr = fis.read();
								}
								// read in the spot that is being overwritten
								String realSpot;
								Integer bv;
								byte[] by = new byte[3];
								int counter = 0;
								// read in real spot
								while (curr > 47 && curr < 58) {
									bv = curr;
									if (counter < 3) {
										by[counter] = bv.byteValue();
										counter++;
									}
									curr = fis.read();
								}
								// trim result to fit into a string
								byte[] byFinal = new byte[counter];
								for (int i = 0;i<counter;i++) {
									byFinal[i] = by[i];
								}
								realSpot = new String(byFinal);
								// if this spot is within the actual skins
								int realSpotInt = Integer.valueOf(realSpot);
								if (realSpotInt >= 0 && realSpotInt < Nexus.numSkins) {
									// skip whitespace to get to next digit
									while (curr < 48) {
										curr = fis.read();
									}
									// read in the spot in the custom skin image file
									String customSpot;
									byte[] by2 = new byte[3];
									counter = 0;
									// read the custom spot
									while (curr > 47 && curr < 58) {
										bv = curr;
										if (counter < 3) {
											by2[counter] = bv.byteValue();
											counter++;
										}
										curr = fis.read();
									}
									// trim result to fit into a string
									byte[] by2Final = new byte[counter];
									for (int i = 0;i<counter;i++) {
										by2Final[i] = by2[i];
									}
									customSpot = new String(by2Final);
									// now apply the changes for this custom skin
									int customSpotInt = Integer.valueOf(customSpot);
									Nexus.customSkins[realSpotInt] = customSpotInt;
									System.out.println("Custom skin loaded.");
								} else {
									// otherwise skip
									System.out.println("Cannot apply custom skin at skin #" + realSpot + ", out of bounds!");
									// since we stopped halfway through the line,
									// skip the rest of the line
									while (curr != 10 && curr != 13 && curr != -1) {
										curr = fis.read();
									}
								}
							} else {
								System.out.println("Cannot load custom skin if the custom skin file has not been loaded first!");
							}
						} else if (curr == 111) {
							// custom object
							if (foundObjects == true) {
								// skip to the first integer value
								// - is 45
								curr = fis.read();
								while (curr < 45) {
									curr = fis.read();
								}
								// Now we are at the first number. Loop 8 times for each value, and
								// if at any point we reach something that isn't a number, break
								// the loop and skip to the next line. Once we finish with the 8
								// values, check for one more letter that indicates whether the
								// object is always on top or level with the player. Also if the first
								// character before the digits is -, then it is a negative number.
								// Also check for a number of frames of animation
								int coValues[] = new int[8];
								boolean alwaysOnTop = false;
								boolean goodObject = true, stillGoodObject = true, tooFar = false;
								int animNumInt = 1;
								// read each number value
								for (int i = 0;i<8;i++) {
									boolean positive = true;
									String currValue;
									Integer bv;
									byte[] by = new byte[4];
									int counter = 0;
									// first check if there is a -, indicating
									// a negative number
									if (curr == 45) {
										positive = false;
										curr = fis.read();
									}
									// now read the digits
									while (curr > 47 && curr < 58) {
										bv = curr;
										if (counter < 4) {
											by[counter] = bv.byteValue();
											counter++;
										}
										curr = fis.read();
									}
									// trim result to fit into a string
									byte[] byFinal = new byte[counter];
									for (int j = 0;j<counter;j++) {
										byFinal[j] = by[j];
									}
									currValue = new String(byFinal);
									// try to change it into an integer. If it doesn't work abandon the object's creation
									try {
										int currValueInt = Integer.valueOf(currValue);
										if (positive == false) {
											currValueInt*=-1;
										}
										coValues[i] = currValueInt;
									} catch (Exception e) {
										if (tooFar == false) {
											System.out.println("Bad value found for a custom object: " + currValue + ", abandoning this object\'s creation...");
											goodObject = false;
										}
										break;
									}
									// now skip to the next value
									while (curr < 45) {
										// If we're missing both the frames of animation number and
										// the alwaysOnTop value, don't try to skip to the end
										// of the line later and note that this object
										// isn't good
										if (curr == 10 || curr == 13) {
											goodObject = false;
											tooFar = true;
											System.out.println("Missing values, skipping this object\'s creation...");
											break;
										}
										curr = fis.read();
									}
								}	
								if (goodObject == true) {
									// If the object is still good, check to see the number of frames of animation
									// and the value for alwaysOnTop. If either are not there, abandon the object's creation

									// attempt to read in the frames of animation
									String animNum;
									Integer bv;
									byte[] by = new byte[4];
									int counter = 0;
									// now read the digits
									while (curr > 47 && curr < 58) {
										bv = curr;
										if (counter < 4) {
											by[counter] = bv.byteValue();
											counter++;
										}
										curr = fis.read();
									}
									// trim result to fit into a string
									byte[] byFinal = new byte[counter];
									for (int i = 0;i<counter;i++) {
										byFinal[i] = by[i];
									}
									animNum = new String(byFinal);
									// try to change it into an integer. If it doesn't work abandon the object's creation
									try {
										animNumInt = Integer.valueOf(animNum);
										// checking to make sure the value is valid
										if (animNumInt < 1) {
											animNumInt = 1;
										}
									} catch (Exception e) {
										System.out.println("Bad value found for frames of animation, abandoning this object\'s creation...");
										stillGoodObject = false;
									}
									if (stillGoodObject == true) {
										// skip whitespace to get to letter value
										while (curr < 48) {
											// if we had a good value for frames of
											// animation, but now we don't have a value
											// for alwaysOnTop, note that we went
											// to the next line
											if (curr == 10 || curr == 13) {
												tooFar = true;
												System.out.println("Missing value for always on top, skipping this object\'s creation...");
												break;
											}
											curr = fis.read();
										}
										if (curr == 84 || curr == 116) {
											// 84 = T, 116 = t
											alwaysOnTop = true;
											// make an always on top object
											Nexus.ros[currObject] = new RelativeObject(
												coValues[0],
												coValues[1],
												coValues[2],
												coValues[3],
												coValues[4],
												coValues[5],
												coValues[6],
												coValues[7],
												animNumInt,
												alwaysOnTop);
											currObject++;
											System.out.println("Always on Top Object created.");
										} else if (curr == 70 || curr == 102) {
											// 70 = F, 102 = f
											alwaysOnTop = false;
											// make a level with player object
											Nexus.ros[currObject] = new RelativeObject(
												coValues[0],
												coValues[1],
												coValues[2],
												coValues[3],
												coValues[4],
												coValues[5],
												coValues[6],
												coValues[7],
												animNumInt,
												alwaysOnTop);
											currObject++;
											System.out.println("Level with Player Object created.");
										} else if (tooFar == false) {
											// if we know we didn't go too far, then it was just a bad value
											System.out.println("Bad value for always on top, skipping this object\'s creation...");
										}
									}
								}
								// getting to the end of the line. Make sure
								// we take into account situations where we don't
								// have either the frames of animation value or
								// the always on top value
								while (curr != 10 && curr != 13 && tooFar == false && curr != -1) {
									curr = fis.read();
								}
							} else {
								System.out.println("Cannot load custom object unless the custom object file has been loaded!");
							}
						} else {
							System.out.println("Unknown custom item type, skipping this line...");
						}
					} else {
						System.out.println("Found a bad line, skipping...");
						while (curr != 10 && curr != 13 && curr != -1) {
							curr = fis.read();
						}
					}
					while (curr < 48 && curr != -1) {
						curr = fis.read();
					}
				}
				System.out.println("Finished with custom file loading!\n");
				// once we finish custom file loading, apply the last of the custom items
				if (foundLand == true) {
					Nexus.land = ImageIO.read(fl);
				}
				if (foundObjects == true) {
					Nexus.objects = ImageIO.read(fo);
					// set the value so we only loop so much in Nexus.java
					// when adding in the objects
					if (currObject != 0) {
						Nexus.numObjects = currObject;
					}
				}
				if (foundSkins == true) {
					Nexus.imCustom = ImageIO.read(fs);
				}
			}
		} catch (Exception e) {System.out.println("Error reading custom data: " + e);}

		try {fis.close();} catch (Exception e) {}
	}
	
	void loadDefaultObjectData () {
		Nexus.numObjects = 40;
		Nexus.ros = new RelativeObject[Nexus.numObjects];

		// adding in main big structure
		Nexus.ros[0] = new RelativeObject(-256,224,512,512,0,0,64,64,1,true);
		// adding the big rock
		Nexus.ros[1] = new RelativeObject(976,-276,256,256,64,64,32,32,1,false);
		Nexus.ros[1].setBoundaryGaps(248,8,0,8);
		// adding two trees in the top left
		Nexus.ros[2] = new RelativeObject(-1072,460,384,384,0,64,32,32,1,false);
		Nexus.ros[2].setBoundaryGaps(360,88,0,88);
		Nexus.ros[3] = new RelativeObject(-636,880,320,320,0,64,32,32,1,false);
		Nexus.ros[3].setBoundaryGaps(300,72,0,72);

		// making the frogs
		Nexus.ros[4] = new RelativeObject(-416,400,32,32,64,0,8,8,8,false);
		Nexus.ros[5] = new RelativeObject(800,430,32,32,64,8,8,8,8,false);
		Nexus.ros[6] = new RelativeObject(-370,-300,32,32,64,16,8,8,8,false);
		Nexus.ros[7] = new RelativeObject(900,-250,32,32,64,24,8,8,8,false);

		// picnic scene
		// fire
		Nexus.ros[8] = new RelativeObject(-950,-150,112,112,0,112,16,16,4,false);
		// logs
		Nexus.ros[9] = new RelativeObject(-1040,-210,64,64,64,112,16,16,1,false);
		Nexus.ros[9].setBoundaryGaps(48,8,0,8);
		Nexus.ros[10] = new RelativeObject(-822,-180,64,64,64,112,16,16,1,false);
		Nexus.ros[10].setBoundaryGaps(48,8,0,8);
		Nexus.ros[11] = new RelativeObject(-970,-84,128,64,64,112,16,16,1,false);
		Nexus.ros[11].setBoundaryGaps(48,8,0,8);
		// basket and umbrella
		Nexus.ros[12] = new RelativeObject(-850,-250,64,64,80,112,16,16,1,false);
		Nexus.ros[13] = new RelativeObject(-930,-320,96,96,96,112,16,16,1,true);

		// adding in the stones
		// bottom right of map
		Nexus.ros[14] = new RelativeObject(878,-428,64,64,0,96,16,16,1,false);
		Nexus.ros[14].setBoundaryGaps(56,4,0,4);
		Nexus.ros[15] = new RelativeObject(1168,-190,64,64,16,96,16,16,1,false);
		Nexus.ros[15].setBoundaryGaps(56,4,0,4);
		Nexus.ros[16] = new RelativeObject(600,-70,80,80,32,96,16,16,1,false);
		Nexus.ros[16].setBoundaryGaps(70,4,0,4);
		Nexus.ros[17] = new RelativeObject(570,-326,96,96,48,96,16,16,1,false);
		Nexus.ros[17].setBoundaryGaps(84,4,0,4);
		// bottom middle
		Nexus.ros[18] = new RelativeObject(76,-576,80,80,32,96,16,16,1,false);
		Nexus.ros[18].setBoundaryGaps(70,4,0,4);
		Nexus.ros[19] = new RelativeObject(228,-564,128,128,48,96,16,16,1,false);
		Nexus.ros[19].setBoundaryGaps(112,4,0,4);
		// near center
		Nexus.ros[20] = new RelativeObject(-452,110,64,64,0,96,16,16,1,false);
		Nexus.ros[20].setBoundaryGaps(56,4,0,4);
		// top left
		Nexus.ros[21] = new RelativeObject(-640,360,64,64,48,96,16,16,1,false);
		Nexus.ros[21].setBoundaryGaps(56,4,0,4);
		Nexus.ros[22] = new RelativeObject(-1122,140,96,96,16,96,16,16,1,false);
		Nexus.ros[22].setBoundaryGaps(84,4,0,4);
		// top middle
		Nexus.ros[23] = new RelativeObject(-258,640,96,96,32,96,16,16,1,false);
		Nexus.ros[23].setBoundaryGaps(84,4,0,4);

		// adding in fences!

		// first bottom left fences
		// first the left-most post and vertical fence
		Nexus.ros[24] = new RelativeObject(-640,-356,12,64,124,32,3,16,1,false);
		Nexus.ros[24].setBoundaryGaps(0,0,0,0);
		Nexus.ros[25] = new RelativeObject(-640,-420,12,60,96,33,3,15,1,false);
		Nexus.ros[25].setBoundaryGaps(-1,0,2,0);
		// then the horizontal fences from left to right
		Nexus.ros[26] = new RelativeObject(-628,-420,100,60,99,33,25,15,1,false);
		Nexus.ros[26].setBoundaryGaps(50,-1,0,-1);
		Nexus.ros[27] = new RelativeObject(-528,-420,84,60,103,33,21,15,1,false);
		Nexus.ros[27].setBoundaryGaps(50,-1,0,-1);
		Nexus.ros[28] = new RelativeObject(-444,-420,84,60,103,33,21,15,1,false);
		Nexus.ros[28].setBoundaryGaps(50,-1,0,-1);
		Nexus.ros[29] = new RelativeObject(-360,-420,84,60,103,33,21,15,1,false);
		Nexus.ros[29].setBoundaryGaps(50,-1,0,-1);
		Nexus.ros[30] = new RelativeObject(-276,-420,84,60,103,33,21,15,1,false);
		Nexus.ros[30].setBoundaryGaps(50,-1,0,-1);
		Nexus.ros[31] = new RelativeObject(-192,-420,84,60,103,33,21,15,1,false);
		Nexus.ros[31].setBoundaryGaps(50,-1,0,0);

		// adding in some firs in the top right!
		Nexus.ros[32] = new RelativeObject(870,440,400,400,32,64,32,32,1,false);
		Nexus.ros[32].setBoundaryGaps(384,128,0,128);
		Nexus.ros[33] = new RelativeObject(450,720,480,480,32,64,32,32,1,false);
		Nexus.ros[33].setBoundaryGaps(464,160,0,148);

		// placing a fir down below in the bottom middle
		Nexus.ros[34] = new RelativeObject(200,-168,400,400,32,64,32,32,1,false);
		Nexus.ros[34].setBoundaryGaps(384,128,0,128);

		// placing an oak to the right of the bonfire
		Nexus.ros[35] = new RelativeObject(-680,0,384,384,0,64,32,32,1,false);
		Nexus.ros[35].setBoundaryGaps(360,88,0,88);

		// adding makeshift posts for the structure in the middle!
		// the players wont see these since the structure is above everything
		// else, so I'm going to make these transparent but still fully blocking
		Nexus.ros[36] = new RelativeObject(-256,224,64,64,0,0,8,8,1,false);
		Nexus.ros[36].setBoundaryGaps(16,8,0,8);
		Nexus.ros[37] = new RelativeObject(-256,-224,64,64,0,0,8,8,1,false);
		Nexus.ros[37].setBoundaryGaps(16,8,0,8);
		Nexus.ros[38] = new RelativeObject(192,-224,64,64,0,0,8,8,1,false);
		Nexus.ros[38].setBoundaryGaps(16,8,0,8);
		Nexus.ros[39] = new RelativeObject(192,224,64,64,0,0,8,8,1,false);
		Nexus.ros[39].setBoundaryGaps(16,8,0,8);
		
	}
}
