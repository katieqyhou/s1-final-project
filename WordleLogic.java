import javax.swing.JFrame;
import javax.swing.JOptionPane;
import java.util.ArrayList;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class WordleLogic {
    private String guess;
    private String secret;
    private String updatedSecret;
    private ArrayList<Integer> board;

    public WordleLogic() {
        this.secret = "needy";
        this.updatedSecret = "needy";
        board = new ArrayList<Integer>();
        for (int i = 0; i < 5; i++) {
            board.add(0);
        }

        // try {
        //     List<String> lines = Files.readAllLines(Path.of("Words.txt"));
        //     ArrayList<String> words = new ArrayList<>(lines);
        //     int randomNum = (int)(Math.random() * words.size());
        //     this.secret = words.get(randomNum);
        //     this.updatedSecret = this.secret;
        // } catch (IOException e) {
        //     e.printStackTrace();
        // }
    }

    public boolean inWord(String guessIndex, String eitherSecret) {
        int count = 0;
        for (int i = 0; i < 5; i++) {
            String s = (eitherSecret).substring(i, i + 1);
            if (guessIndex.equals(s))
                count++;
        }

        return count > 0;
    }

    public void findGreens() {
        // check guess for greens and replace them with _
        for (int i = 0; i < 5; i++) {
            String s = (this.secret).substring(i, i + 1);
            String u = (this.guess).substring(i, i + 1);
            if (u.equals(s)) {
                (this.board).set(i, 2);
                this.updatedSecret = (this.updatedSecret).substring(0, i) + "_" + (this.updatedSecret).substring(i + 1);
            }
        }
    }

    public void findYellows() {
        // check guess for yellows and replace matched letter in updatedSecret with _
        for (int i = 0; i < 5; i++) {
            // Skip spots that were already marked green (2)
            if ((this.board).get(i) == 2) {
                continue;
            }

            String u = (this.guess).substring(i, i + 1);
            if (inWord(u, this.updatedSecret)) {
                (this.board).set(i, 1);
                
                // Find the index of that matched letter in updatedSecret and replace it with "_"
                int matchIndex = (this.updatedSecret).indexOf(u);
                this.updatedSecret = (this.updatedSecret).substring(0, matchIndex) + "_" + (this.updatedSecret).substring(matchIndex + 1);
            }
        }
    }

    public void findGrays() {
        // Optional now since board resets to 0 on every guess,
        // kept here in case your main method still calls it!
        for (int i = 0; i < 5; i++) {
            if ((this.board).get(i) != 2 && (this.board).get(i) != 1) {
                (this.board).set(i, 0);
            }
        }
    }

    public void guessAgain() {
        // Reset board and updatedSecret for the new guess
        this.updatedSecret = this.secret;
        for (int i = 0; i < 5; i++) {
            (this.board).set(i, 0);
        }
        this.guess = askForInput("Guess: ");
    }

    public ArrayList<Integer> getBoard() {
        return this.board;
    }

    public String getSecret() {
        return this.secret;
    }

    public String getGuess() {
        return this.guess;
    }

    public String getUpdatedSecret() {
        return this.updatedSecret;
    }

    public String askForInput(String q) {
        String s = (String) JOptionPane.showInputDialog(
            new JFrame(),
            q,
            "Input Dialog",
            JOptionPane.PLAIN_MESSAGE
        );
        return s;
    }
}