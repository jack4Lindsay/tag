import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseEvent;
/*
	The listener for the window class!
	This will pay attention to the size of the
	window and adjust the screen components accordingly
*/
class ListenerForWindow extends ComponentAdapter implements MouseListener{
	public void componentResized(ComponentEvent ce){
		Nexus.x = ce.getComponent().getX();
		Nexus.y = ce.getComponent().getY();
		Nexus.l = ce.getComponent().getWidth();
		Nexus.h = ce.getComponent().getHeight();
		Nexus.changeAll();
	}
	public void mouseReleased (MouseEvent me) {
		if (Nexus.jf.isFocusOwner() == false) {
			Nexus.jf.requestFocusInWindow();
		}
	}
	public void mouseEntered (MouseEvent me) {}
	public void mouseExited (MouseEvent me) {}
	public void mouseClicked (MouseEvent me) {}
	public void mousePressed (MouseEvent me) {}
}
