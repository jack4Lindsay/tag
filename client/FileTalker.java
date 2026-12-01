import java.io.FileOutputStream;
import java.io.FileInputStream;
import java.io.File;
import java.io.FilePermission;

/*
 *	This is the file talker class!
 *	This will be used for writing and reading data
 *	to our save file, save.tag
 * */
class FileTalker{
	// making some variables to hold values
	FileOutputStream fos;
	FileInputStream fis;
	File fi;
	String dirToSaveIn = System.getProperty("user.home")+"\\tag";
	// needed to make this permissions object because it was being weird
	FilePermission fp = new FilePermission(dirToSaveIn+"\\-","read,write");
	// the version of saving we will do. The loading version will be
	// determined by reading the first character of the save file, as
	// is described below
	int version = 2;
	FileTalker(){
		// making the save dir if we don't have it already
		File makeSaveDir = new File(dirToSaveIn);
		makeSaveDir.mkdir();
		// making the actual save file
		fi = new File(dirToSaveIn+"\\save.tag");
	}
	// this is the loading function. It will access the save file and
	// load according to the version of the save file. The version of
	// the save file is indicated by the first character read from the file
	void loadData(){
		try{
			fis = new FileInputStream(fi);
			int inputVersion = fis.read()-48;
			// if it is a version 0 save file
			if(inputVersion == 0){
				// reading in how many points we have
				int le = fis.read()-48;
				byte[] by = new byte[le];
				for(int i = 0;i<le;i++){
					Integer bv = fis.read();
					by[i] = bv.byteValue();
				}
				String po = new String(by);
				Nexus.points = Integer.valueOf(po);
				// reading in which skins we have unlocked. This is a bad
				// strategy because its bound by a specific number of skins,
				// version 1 saving is much better
				int prevNumSkins = fis.read()-48;
				for(int i = 0;i<prevNumSkins;i++){
					Nexus.unlockedSkins[i] = fis.read()-48;
				}
			// if it is a version 1 save file
			} else if (inputVersion == 1) {
				// reading in how many points we have
				int le = fis.read()-48;
				byte[] by = new byte[le];
				for(int i = 0;i<le;i++){
					Integer bv = fis.read();
					by[i] = bv.byteValue();
				}
				String po = new String(by);
				Nexus.points = Integer.valueOf(po);
				// reading in which skins we have
				int currSkin = fis.read()-48;
				int counter = 0;
				while (currSkin != 2) {
					Nexus.unlockedSkins[counter] = currSkin;
					currSkin = fis.read()-48;
					counter++;
				}
			} else if (inputVersion == 2) {
				// new menu additions! I took the code from where
				// they are usually changed and updated

				// read in our theme - we'll actually update
				// it later in the Nexus constructor
				Nexus.currTheme = fis.read()-48;
				// read in our music volume
				Nexus.musicVolume = fis.read()-48;
				// read in our sound effects volume
				Nexus.soundEffectsVolume = fis.read()-48;
				// then read in our emote toggle settings
				Nexus.toggleEmoteMode = fis.read()-48;

				// reading in how many points we have
				int le = fis.read()-48;
				byte[] by = new byte[le];
				for(int i = 0;i<le;i++){
					Integer bv = fis.read();
					by[i] = bv.byteValue();
				}
				String po = new String(by);
				Nexus.points = Integer.valueOf(po);
				// reading in which skins we have
				int currSkin = fis.read()-48;
				int counter = 0;
				while (currSkin != 2) {
					Nexus.unlockedSkins[counter] = currSkin;
					currSkin = fis.read()-48;
					counter++;
				}
			}
			// once were done, close the stream
			fis.close();
			System.out.println("Version " + inputVersion + " data loaded successfully.");
		}catch(Exception e){
			System.out.println("Error loading player data: " + e);
		}
	}
	// the saving function! This is called when we press 'v'. It will save the following:
	// - the save file version
	// - how many points we have
	// - which skins we have unlocked
	void saveData(){
		try{
			fos = new FileOutputStream(fi);
			// writing the save version
			fos.write(version+48);

			// writing our new menu variables!
			// theme
			fos.write(Nexus.currTheme+48);
			// music volume
			fos.write(Nexus.musicVolume+48);
			// sound effects volume
			fos.write(Nexus.soundEffectsVolume+48);
			// toggle emote mode
			fos.write(Nexus.toggleEmoteMode+48);

			// writing the amount of points we have
			String po = String.valueOf(Nexus.points);
			int le = po.length();
			byte[] by = po.getBytes();
			fos.write(le+48);
			for(int i = 0;i<le;i++){
				fos.write(by[i]);
			}
			// writing the skins that we have
			for(int i = 0;i<Nexus.numSkins;i++){
				fos.write(Nexus.unlockedSkins[i]+48);
			}
			// ending with a '2' character. This is the best part of
			// version 1 saving. This means that no matter how many skins
			// our current version has, the loading will simply look for
			// the '2' at the end of loading to know when it should be done.
			fos.write(50);

			fos.close();
			System.out.println("Data saved successfully.");
			// sending out the alert that saving worked!
			Alert newa = new Alert("Saved!");
			Nexus.addAlert(newa);
		}catch(Exception e){
			System.out.println("Error saving player data: " + e);
		}
	}
}
