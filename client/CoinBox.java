import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Color;
import java.awt.image.BufferedImage;
import javax.swing.SwingConstants;
/*
	This is our coin box! This will display
	how many coins the player has
*/
class CoinBox extends TemplateBox implements Runnable{
	Thread t;
	int tt = 2;
	boolean alive = true;
	BufferedImage c = Nexus.coin;
	int newCoins = 0;
	CoinBox(int inpx, int inpy, int inpl, int inph, String te){
		super(inpx, inpy, inpl, inph, te);
		text.setHorizontalAlignment(SwingConstants.LEFT);
		text.setBounds(8,0,l,h);
		t = new Thread(Nexus.aasp,this);
		t.start();
	}
	// sort of needs to override the paint
	// function from the template box so that
	// we can add the coin in
	public void paintComponent(Graphics com){
		Graphics2D g = (Graphics2D) com;
		g.setColor(Color.BLACK);
		g.fill(bkgdo);
		g.setColor(theme);
		g.fill(bkgd);
		g.drawImage(c,l-32,h-32,l,h,0,0,16,16,null);
	}
	void change(int inpx, int inpy){
		x = inpx;
		y = inpy;
		setBounds(x,y,l,h);
		bkgdo.setFrame(0,0,l,h);
		bkgd.setFrame(4,4,l-8,h-8);
		text.setBounds(8,0,l,h);
	}
	public void run(){
		while(alive == true){
			// if we are supposed to get new coins, send them to the box!
			if(newCoins != 0){
				sendCoins(newCoins);
				newCoins = 0;
			}
			try{t.sleep(tt);}catch(Exception e){}
		}
	}
	// updating our coins. If we get more, add them, otherwise
	// subtract them (add the negative in other words)
	void updatePoints(int inpNum){
		if(inpNum > 0){
			newCoins = inpNum;
			// also if we get more coins,
			// add it to our currentMatchCoins variable
			Nexus.currentMatchCoins+=inpNum;
		}else{
			Nexus.points+=inpNum;
			setText("" + Nexus.points);
		}
	}
	// the send coins function! This will make the coin objects
	// repeatedly for how many coins we are supposed to get, and
	// they'll fly one by one to the coin box!
	void sendCoins(int inpNum){
		for(int i = 0;i<inpNum;i++){
			try{
				FlyingCoin newCoin = new FlyingCoin((Nexus.l/2)-16,(Nexus.h/2)-96,x+l-32,y+h-32);
				Nexus.jf.add(newCoin);
				Nexus.jl.setLayer(newCoin,110);
			}catch(Exception e){}
			try{t.sleep(25);}catch(Exception e){}
		}
		try{t.sleep(600);}catch(Exception e){}
		for(int i = 0;i<inpNum;i++){
			Nexus.points++;
			setText("" + Nexus.points);
			try{t.sleep(25);}catch(Exception e){}
		}
	}
}
