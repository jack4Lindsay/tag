import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import java.awt.Color;
import java.awt.event.MouseListener;
import java.awt.event.MouseEvent;
/*
	Our template box class! Other boxes
	can extend this for nice functionalities
*/
class TemplateBox extends JComponent implements MouseListener{
	int x = 0, y = 0, l = 64, h = 32;
	JLabel text = new JLabel("DEFAULT TEXT");
	Rectangle2D.Float bkgdo = new Rectangle2D.Float(), bkgd = new Rectangle2D.Float();
	// some variables for knowing if the mouse is present or not
	boolean pressed = false, mousePresent = false;
	// we'll add these theme colors so we can switch the color of our boxes!
	// CUSTOMIZATION YUSS
	static Color t1 = new Color(255,255,255), t1d = new Color(192,192,192), t1dd = new Color(128,128,128);
	static Color t2 = new Color(255,128,128), t2d = new Color(192,64,64), t2dd = new Color(128,0,0);
	static Color t3 = new Color(255,192,128), t3d = new Color(192,128,64), t3dd = new Color(128,64,0);
	static Color t4 = new Color(255,255,128), t4d = new Color(192,192,64), t4dd = new Color(128,128,0);
	static Color t5 = new Color(128,255,128), t5d = new Color(64,192,64), t5dd = new Color(0,128,0);
	static Color t6 = new Color(128,255,255), t6d = new Color(64,192,192), t6dd = new Color(0,128,128);
	static Color t7 = new Color(128,128,255), t7d = new Color(64,64,192), t7dd = new Color(0,0,128);
	static Color t8 = new Color(192,128,255), t8d = new Color(128,64,192), t8dd = new Color(64,0,128);
	static Color t9 = new Color(255,128,255), t9d = new Color(192,64,192), t9dd = new Color(128,0,128);
	// little arrays so we can skip through the themes
	static Color themes[] = {t1,t2,t3,t4,t5,t6,t7,t8,t9};
	static Color darkerThemes[] = {t1d,t2d,t3d,t4d,t5d,t6d,t7d,t8d,t9d};
	static Color darkestThemes[] = {t1dd,t2dd,t3dd,t4dd,t5dd,t6dd,t7dd,t8dd,t9dd};
	// and we'll use these variables to hold the current themes
	static Color theme = themes[Nexus.currTheme];
	static Color darkerTheme = darkerThemes[Nexus.currTheme];
	static Color darkestTheme = darkestThemes[Nexus.currTheme];
	// made a constructor for the different boxes that
	// extend from this
	TemplateBox (int inpx, int inpy, int inpl, int inph) {
		x = inpx;
		y = inpy;
		l = inpl;
		h = inph;
		setBounds(x,y,l,h);
		bkgdo.setFrame(0,0,l,h);
		bkgd.setFrame(4,4,l-8,h-8);
		addMouseListener(this);
	}
	// the usual constructor
	TemplateBox (int inpx, int inpy, int inpl, int inph, String t) {
		x = inpx;
		y = inpy;
		l = inpl;
		h = inph;
		setBounds(x,y,l,h);
		bkgdo.setFrame(0,0,l,h);
		bkgd.setFrame(4,4,l-8,h-8);
		addMouseListener(this);

		text.setText(t);
		text.setBounds(0,0,l,h);
		text.setFont(Nexus.font);
		text.setHorizontalAlignment(SwingConstants.CENTER);
		text.setVerticalAlignment(SwingConstants.CENTER);
		add(text);
	}
	public void paintComponent(Graphics com){
		Graphics2D g = (Graphics2D) com;
		g.setColor(Color.BLACK);
		g.fill(bkgdo);
		g.setColor(theme);
		g.fill(bkgd);
	}
	void setText(String t){
		text.setText(t);
	}
	// little static function for updating the global theme colors
	static void updateTheme () {
		theme = themes[Nexus.currTheme];
		darkerTheme = darkerThemes[Nexus.currTheme];
		darkestTheme = darkestThemes[Nexus.currTheme];
		// also let's update a few things manually
		Nexus.menu.controls.setBackground(theme);
		Nexus.plb.names.setBackground(theme);
	}
	void change(int inpx, int inpy, int inpl, int inph){
		x = inpx;
		y = inpy;
		l = inpl;
		h = inph;
		setBounds(x,y,l,h);
		bkgdo.setFrame(0,0,l,h);
		bkgd.setFrame(4,4,l-8,h-8);
	}
	// now all of the mouse related functions. These can be
	// overridden by extending subclasses
	public void mouseEntered(MouseEvent me){}
	public void mouseExited(MouseEvent me){}
	public void mousePressed(MouseEvent me){}
	public void mouseReleased(MouseEvent me){}
	public void mouseClicked(MouseEvent me){}
}
