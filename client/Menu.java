import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.JTextArea;
/*
	This is the menu class! This will be the
	main menu that pops up when the player hits
	ESCAPE or something like that. It will have our
	options and exit button and whatnot
*/

class Menu extends TemplateBox {
	JLabel changeTheme = new JLabel("Change Theme:");
	JLabel music = new JLabel("Music Volume:");
	JLabel se = new JLabel("Sound Effects Volume:");
	JLabel toggleEmotes = new JLabel("Toggle Emotes:");
	JTextArea controls = new JTextArea("Controls:\n\nW/A/S/D: Move Character\t\tQ/E: Emotes\tV: Save\n\nSHIFT: Connect to a Server\t\tO: Disconnect From a Server\n\nLeft/Right Arrow Key = Change Skin\tX: Locator Arrows (Runners Only)\n\nSPACEBAR: Start the Match (Host Only)\tB: Open/Close the Shop\n\n1/2/3/4 or Clicking: Use Abilities (Teleport, Darkness, Invisibility, Speed Boost)");
	ArrowAdjuster themeDown, themeUp, musicDown, musicUp, seDown, seUp, toggleEmoteDown, toggleEmoteUp;
	TemplateBox musicVolumeDisplay, soundEffectsVolumeDisplay, toggleEmoteDisplay;
	Menu (int inpx, int inpy, int inpl, int inph, String te) {
		super(inpx, inpy, inpl, inph);

		text.setText(te);
		text.setBounds(0,20,l,40);
		text.setFont(Nexus.font);
		text.setHorizontalAlignment(SwingConstants.CENTER);
		text.setVerticalAlignment(SwingConstants.TOP);
		add(text);

		// adding in the adjustment arrows for
		// the theme and music / sound effect volumes,
		// as well as the emote toggling
		themeDown = new ArrowAdjuster(105,80,0);
		add(themeDown);
		themeUp = new ArrowAdjuster(150,80,1);
		add(themeUp);

		musicDown = new ArrowAdjuster(400,80,2);
		add(musicDown);
		musicUp = new ArrowAdjuster(516,80,3);
		add(musicUp);

		seDown = new ArrowAdjuster(400,150,4);
		add(seDown);
		seUp = new ArrowAdjuster(516,150,5);
		add(seUp);

		toggleEmoteDown = new ArrowAdjuster(70,150,6);
		add(toggleEmoteDown);
		toggleEmoteUp = new ArrowAdjuster(186,150,7);
		add(toggleEmoteUp);
		// adding the theme change display
		changeTheme.setBounds(85,50,150,32);
		changeTheme.setFont(Nexus.font);
		add(changeTheme);
		// adding the displays for the two volumes
		music.setBounds(400,50,150,32);
		music.setFont(Nexus.font);
		add(music);
		musicVolumeDisplay = new TemplateBox(450,80,48,32,""+Nexus.musicVolume);
		add(musicVolumeDisplay);
		se.setBounds(400,120,200,32);
		se.setFont(Nexus.font);
		add(se);
		soundEffectsVolumeDisplay = new TemplateBox(450,150,48,32,""+Nexus.soundEffectsVolume);
		add(soundEffectsVolumeDisplay);
		// adding the toggle emote display and box
		toggleEmotes.setBounds(70,120,150,32);
		toggleEmotes.setFont(Nexus.font);
		add(toggleEmotes);
		toggleEmoteDisplay = new TemplateBox(120,150,48,32,"Off");
		add(toggleEmoteDisplay);

		// adding in the box to show our controls
		controls.setBounds(50,225,600,225);
		controls.setFont(Nexus.font);
		controls.setEditable(false);
		add(controls);

		setVisible(false);
	}
}
