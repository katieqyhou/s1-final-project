import java.awt.*;
import javax.swing.*;


public class WordleGraphics extends JPanel {
 
  private int myWindowWidth = 300;
  private int myWindowHeight = 400;


 
  public WordleGraphics() {
     JFrame easel = new JFrame();    
     easel.setSize (myWindowWidth, myWindowHeight);
     easel.setDefaultCloseOperation (JFrame.EXIT_ON_CLOSE);
     easel.add (this);
     easel.setVisible (true);


  }
 
  public void paintComponent (Graphics g) {
    for (int i = 0; i < 6; i++){
        g.drawRect(50, 50+120*i, 100, 100);
        g.drawRect(170, 50+120*i, 100, 100); 
        g.drawRect(290, 50+120*i, 100, 100); 
        g.drawRect(410, 50+120*i, 100, 100); 
        g.drawRect(530, 50+120*i, 100, 100);


    }


  }


  public void fillGray (Graphics g, int x1, int x2, int y1, int y2) {
     g.setColor(Color.gray);
     g.fillRect(x1, x2, y1, y2);  
  }


  public void fillYellow (Graphics g, int x1, int x2, int y1, int y2) {
     g.setColor(Color.yellow);
     g.fillRect(x1, x2, y1, y2);  
  }


  public void fillGreen (Graphics g, int x1, int x2, int y1, int y2) {
      g.setColor(Color.green);
      g.fillRect(x1, x2, y1, y2);
  }




}

