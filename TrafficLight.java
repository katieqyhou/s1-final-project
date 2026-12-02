import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class TrafficLight extends JPanel implements MouseListener, MouseMotionListener{
    private int xClick=-9999;
	private int yClick=-9999;
	private int numclick=0;
    public TrafficLight () {
        JFrame myFrame = new JFrame();      
        myFrame.setSize (300, 300);
        myFrame.add (this);
        myFrame.setVisible (true);
                
        addMouseListener (this);
		addMouseMotionListener(this);
    }
    public void paintComponent(Graphics g){
		Graphics2D g2d = (Graphics2D) g;
		g2d.setStroke(new BasicStroke(8f));
		g.drawRect(100, 100, 200, 200);
		g.drawRect(100, 350, 200, 200);
		g.drawRect(100, 600, 200, 200);
	
		
		 if( numclick%3==0){
			g.setColor(Color.green);
			g.fillRect(104, 104, 192, 192);
		 }
		 if( numclick%3==2){	
			g.setColor(Color.gray);
			g.fillRect(104, 354, 192, 192);}
		if( numclick%3==1){
			g.setColor(Color.yellow);
			g.fillRect(104, 604, 192, 192);}

			
	}
	public void mouseDragged( MouseEvent event){
	}
	public void mouseMoved(MouseEvent event){
		xClick = event.getX();
		yClick = event.getY();
		repaint();
	}
    public void mouseClicked (MouseEvent event) {
		
	}

	
	public void mouseReleased (MouseEvent event) {
	}
	
	public void mousePressed (MouseEvent event) {
		numclick = numclick +1;
		repaint();
	}
	
	public void mouseEntered (MouseEvent event) {
	}
	
	public void mouseExited (MouseEvent event) {
	}
}