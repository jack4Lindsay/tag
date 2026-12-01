import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.image.BufferedImage;
/*
	This is the class that displays the
	arrows on screen for runners so that they
	can see who is where on the map!
*/
class Arrows extends JComponent implements Runnable{
	Thread t;
	int tt = 2;
	boolean alive = true;
	int si = 16;
	BufferedImage arrows = Nexus.arrows;
	JLabel[] nums = new JLabel[4];
	int[] numValues = new int[4];
	int[] distances = new int[4];
	int maxDistance = 0, direction = 0;
	Arrows(){
		setBounds(0,0,Nexus.l,Nexus.h);

		for(int i = 0;i<4;i++){
			numValues[i] = 0;
			distances[i] = 0;
			nums[i] = new JLabel("" + numValues[i]);
			nums[i].setFont(Nexus.font);
			nums[i].setVerticalAlignment(SwingConstants.CENTER);
			nums[i].setHorizontalAlignment(SwingConstants.CENTER);
		}
		nums[0].setBounds(si+400,(Nexus.h/2)-(si/2),si,si);
		nums[1].setBounds((Nexus.l/2)-(si/2),si+208,si,si);
		nums[2].setBounds(Nexus.l-(si*2)-416,(Nexus.h/2)-(si/2),si,si);
		nums[3].setBounds((Nexus.l/2)-(si/2),Nexus.h-(si*2)-224,si,si);

		for(int i = 0;i<4;i++){add(nums[i]);}

		t = new Thread(Nexus.aasp,this);
		t.start();
	}
	void change(){
		setBounds(0,0,Nexus.l,Nexus.h);
		nums[0].setBounds(si+400,(Nexus.h/2)-(si/2),si,si);
		nums[1].setBounds((Nexus.l/2)-(si/2),si+208,si,si);
		nums[2].setBounds(Nexus.l-(si*2)-416,(Nexus.h/2)-(si/2),si,si);
		nums[3].setBounds((Nexus.l/2)-(si/2),Nexus.h-(si*2)-224,si,si);
	}
	public void paintComponent(Graphics com){
		Graphics2D g = (Graphics2D) com;
		g.drawImage(arrows,si+384,(Nexus.h/2)-(si/2),(si*2)+384,(Nexus.h/2)+(si/2),0,0,16,16,null);
		g.drawImage(arrows,(Nexus.l/2)-(si/2),si+192,(Nexus.l/2)+(si/2),(si*2)+192,16,0,32,16,null);
		g.drawImage(arrows,Nexus.l-(si*2)-400,(Nexus.h/2)-(si/2),Nexus.l-si-400,(Nexus.h/2)+(si/2),32,0,48,16,null);
		g.drawImage(arrows,(Nexus.l/2)-(si/2),Nexus.h-(si*2)-208,(Nexus.l/2)+(si/2),Nexus.h-si-208,48,0,64,16,null);
	}
	public void run(){
		while(alive == true){
			try{
				updateNumbers();
			}catch(Exception e){}
			try{t.sleep(tt);}catch(Exception e){}
		}
	}
	// here's the function that determines the numbers for each arrow
	void updateNumbers(){
		for(int i = 0;i<4;i++){numValues[i] = 0;}
		for(int i = 0;i<Sockit.numSockets;i++){
			if(Nexus.otherPlayers[i].x != 1 && Nexus.otherPlayers[i].y != 1){
				distances[0] = -1 * ((Nexus.l/2)-(Nexus.otherPlayers[i].s/2)-Nexus.otherPlayers[i].x+Nexus.relx+Nexus.size);
				distances[1] = -1 * ((Nexus.h/2)-(Nexus.otherPlayers[i].s/2)-Nexus.otherPlayers[i].y+Nexus.rely+Nexus.size);
				distances[2] = ((Nexus.l/2)-(Nexus.otherPlayers[i].s/2)-Nexus.otherPlayers[i].x+Nexus.relx) - Nexus.l;
				distances[3] = ((Nexus.h/2)-(Nexus.otherPlayers[i].s/2)-Nexus.otherPlayers[i].y+Nexus.rely) - Nexus.h;
				if(distances[0] > 0 || distances[1] > 0 || distances[2] > 0 || distances[3] > 0){
					maxDistance = 0;
					direction = 0;
					for(int j = 0;j<4;j++){
						if(distances[j] > maxDistance){
							maxDistance = distances[j];
							direction = j;
						}
					}
					numValues[direction]++;
				}
			}
		}
		for(int i = 0;i<4;i++){
			nums[i].setText("" + numValues[i]);
		}
	}
}
