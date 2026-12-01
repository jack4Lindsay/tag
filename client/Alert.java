/*
	Here's our Alert class!
	This is the little rectangle that
	appears when something happens
*/
class Alert extends TemplateBox implements Runnable{
	// setting up some variables
	Thread t;
	int tt = 4;
	boolean alive = true;
	int fx = 0, fy = 0, nx = 0, ny = 0;
	boolean appear = true;
	int timeBeforeDisappear = 1000;
	boolean finished = false;
	int speed = 2;
	// constructor - defines where it starts with x and y, and then
	// where it should go with nx and ny (new x and new y in other words)
	Alert(int inpx, int inpy, int inpl, int inph, int inpnx, int inpny, String inpText){
		super(inpx, inpy, inpl, inph, inpText);
		fx = inpx;
		fy = inpy;
		nx = inpnx;
		ny = inpny;
		setBounds(x,y,l,h);
		bkgdo.setFrame(0,0,l,h);
		bkgd.setFrame(4,4,l-8,h-8);

		t = new Thread(Nexus.aasp,this);
		t.start();
	}
	// also a default constructor of sorts. This is the default
	// alert which appears at the left of the screen
	Alert(String inpText) {
		super(-310, Nexus.h-200, 300, 32, inpText);
		fx = -310;
		fy = Nexus.h-200;
		nx = 8;
		ny = Nexus.h-200;
		setBounds(x,y,l,h);
		bkgdo.setFrame(0,0,l,h);
		bkgd.setFrame(4,4,l-8,h-8);

		t = new Thread(Nexus.aasp,this);
		t.start();
	}
	// the thread's process! Should just go to
	// nx and ny position, stop for a bit, and then
	// retreat to where it was before
	public void run(){
		int counter = 0;
		while(alive == true){
			finished = true;
			if (appear == true) {
				finished = false;
				if (x != nx) {
					if (nx > x) {x+=speed;} else {x-=speed;}
				}
				if (y != ny) {
					if (ny > y) {y+=speed;} else {y-=speed;}
				}
			} else {
				if (x != fx) {
					finished = false;
					if (fx > x) {x+=speed;} else {x-=speed;}
				}
				if (y != fy) {
					finished = false;
					if (fy > y) {y+=speed;} else {y-=speed;}
				}
			}
			setBounds(x,y,l,h);
			counter++;
			if (counter >= timeBeforeDisappear) {
				appear = false;
			}
			if (finished == true) {
				break;
			}
			try{t.sleep(tt);}catch(Exception e){}
		}
		setVisible(false);
		Nexus.jf.remove(this);
	}
}
