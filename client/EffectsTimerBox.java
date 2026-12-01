import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Color;
import java.awt.geom.Rectangle2D;
/*
	This is the effect timer box! This shows the
	cooldown we have when we use an ability. I chose
	not to have this extend the TemplateBox class
	because if it followed the whole color theme change
	thing, it may be confusing if someone chose a red theme
	for their boxes
*/
class EffectsTimerBox extends JComponent{
	int x = 0, y = 0, s = 32;
	Rectangle2D.Float bkgdo = new Rectangle2D.Float(), bkgd = new Rectangle2D.Float();
	JLabel time = new JLabel("10");
	Color changer = Color.WHITE;
	EffectsTimerBox(int inpx, int inpy){
		x = inpx;
		y = inpy;
		setBounds(x,y,s,s);
		bkgdo.setFrame(0,0,s,s);
		bkgd.setFrame(4,4,s-8,s-8);

		time.setBounds(0,0,s,s);
		time.setFont(Nexus.font);
		time.setVerticalAlignment(SwingConstants.CENTER);
		time.setHorizontalAlignment(SwingConstants.CENTER);
		add(time);
	}
	public void paintComponent(Graphics com){
		Graphics2D g = (Graphics2D) com;
		g.setColor(Color.BLACK);
		g.fill(bkgdo);
		g.setColor(changer);
		g.fill(bkgd);
	}
	void change(int inpx, int inpy){
		x = inpx;
		y = inpy;
		setBounds(x,y,s,s);
		bkgdo.setFrame(0,0,s,s);
		bkgd.setFrame(4,4,s-8,s-8);
	}
}
