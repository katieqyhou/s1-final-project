import java.util.Scanner;

public class Wordle {
        public int askForNum(){
        Scanner in = new Scanner(System.in);
        //asks player for an integer and returns that integer.
        System.out.print("Enter a 5 letter word: ");
        int ans = in.nextInt(); 
        return ans;
    }

public String guess(){


    return "";
}


public static void main(String[] args){
    Wordle n = new Wordle();
    int playerNumber = n.askForNum();
        System.out.println("You entered: " + playerNumber);
}
}

