import java.awt.*;
import javax.swing.*;
import java.util.ArrayList;




public class WordleGraphics extends JPanel {


   private int myWindowWidth = 700;
   private int myWindowHeight = 850;




   // Store the colors (0, 1, 2) and letters for all 6 guesses
   private int[][] allColors = new int[6][5];
   private String[][] allLetters = new String[6][5];
   private int currentRow = 0;




   public WordleGraphics() {
       JFrame easel = new JFrame();
       easel.setSize(myWindowWidth, myWindowHeight);
       easel.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       easel.add(this);
       easel.setVisible(true);
   }


   public void updateRow(String guess, ArrayList<Integer> board) {
       if (currentRow < 6) {
           for (int col = 0; col < 5; col++) {
               allLetters[currentRow][col] = guess.substring(col, col + 1).toUpperCase();
               allColors[currentRow][col] = board.get(col);
           }
           currentRow++;
           repaint();
       }
   }




   public void paintComponent(Graphics g) {
       super.paintComponent(g);


       for (int row = 0; row < 6; row++) {
           for (int col = 0; col < 5; col++) {
               int x = 50 + 120 * col;
               int y = 50 + 120 * row;


               if (row < currentRow) {
                   int colorCode = allColors[row][col];


                   if (colorCode == 2) {
                       fillGreen(g, x, y, 100, 100);
                   } else if (colorCode == 1) {
                       fillYellow(g, x, y, 100, 100);
                   } else {
                       fillGray(g, x, y, 100, 100);
                   }
               }


               g.setColor(Color.BLACK);
               g.drawRect(x, y, 100, 100);


               if (row < currentRow && allLetters[row][col] != null) {
                   g.setFont(new Font("Arial", Font.BOLD, 50));
                   g.drawString(allLetters[row][col], x + 32, y + 68);
               }
           }
       }
   }




   public void fillGray(Graphics g, int x1, int y1, int width, int height) {
       g.setColor(Color.gray);
       g.fillRect(x1, y1, width, height);
   }




   public void fillYellow(Graphics g, int x1, int y1, int width, int height) {
       g.setColor(Color.yellow);
       g.fillRect(x1, y1, width, height);
   }




   public void fillGreen(Graphics g, int x1, int y1, int width, int height) {
       g.setColor(Color.green);
       g.fillRect(x1, y1, width, height);
   }
}





