import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.SwingConstants;
import javax.swing.JTextField;
import javax.swing.JLabel;
/*
	This is our connect-to-server box!
	This will come out from the left and ask for an IP
	to connect to
*/
class ConnectToServerBox extends TemplateBox implements Runnable, ActionListener{
	Thread t;
	int tt = 4;
	boolean alive = true;
	int fx = 0, fy = 0, nx = 0, ny = 0;
	boolean appear = false;
	int speed = 2;
	JLabel ipTitle = new JLabel("Server IP:");
	JLabel nameTitle = new JLabel("Your Name:");
	JTextField inpIP = new JTextField(15);
	JTextField inpName = new JTextField("Player");
	ConnectToServerBox(int inpx, int inpy, int inpl, int inph, int inpnx, int inpny, String inpText){
		super(inpx, inpy, inpl, inph, inpText);
		fx = inpx;
		fy = inpy;
		nx = inpnx;
		ny = inpny;

		text.setBounds(0,8,l,h-8);
		text.setVerticalAlignment(SwingConstants.TOP);

		// placing the IP title wording
		ipTitle.setBounds((l/2)-64,h-148,128,32);
		ipTitle.setFont(Nexus.font);
		ipTitle.setHorizontalAlignment(SwingConstants.CENTER);
		add(ipTitle);

		// setting up the IP input box
		inpIP.setFont(Nexus.font);
		inpIP.setBounds((l/2)-64,h-116,128,32);
		inpIP.setHorizontalAlignment(SwingConstants.CENTER);
		inpIP.addActionListener(this);
		add(inpIP);

		// placing the "Your Name" title wording
		nameTitle.setBounds((l/2)-64,h-80,128,32);
		nameTitle.setFont(Nexus.font);
		nameTitle.setHorizontalAlignment(SwingConstants.CENTER);
		add(nameTitle);

		// setting up the box for inputting the players name
		inpName.setFont(Nexus.font);
		inpName.setBounds((l/2)-64,h-48,128,32);
		inpName.setHorizontalAlignment(SwingConstants.CENTER);
		inpName.addActionListener(this);
		// also going to fill it in with an example name
		inpName.setText("Player");
		add(inpName);

		t = new Thread(Nexus.aasp,this);
		t.start();
	}
	public void run(){
		while(alive == true){
			if (appear == true) {
				if (x != nx) {
					if (nx > x) {x+=speed;} else {x-=speed;}
				}
				if (y != ny) {
					if (ny > y) {y+=speed;} else {y-=speed;}
				}
			} else {
				if (x != fx) {
					if (fx > x) {x+=speed;} else {x-=speed;}
				}
				if (y != fy) {
					if (fy > y) {y+=speed;} else {y-=speed;}
				}
			}
			setBounds(x,y,l,h);
			try{t.sleep(tt);}catch(Exception e){}
		}
		setVisible(false);
		Nexus.jf.remove(this);
	}
	// If we want to connect, and the text boxes
	// aren't empty, then try to connect!
	public void actionPerformed(ActionEvent ae){
		if (!inpIP.getText().equals("") && !inpName.getText().equals("")) {
			// if the name is too long then chop off the rest
			if (inpName.getText().length() > Nexus.maxNameLength) {
				Nexus.name = inpName.getText().substring(0,Nexus.maxNameLength);
			} else {
				Nexus.name = inpName.getText();
			}
			Nexus.sock.connect(inpIP.getText());
		}
		appear = false;
		Nexus.jf.requestFocus();
	}

}
