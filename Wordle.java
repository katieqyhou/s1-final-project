import java.util.Scanner;

public class Wordle {
        public int askForNum(){
        Scanner in = new Scanner(System.in);
        //asks player for an integer and returns that integer.
        System.out.print("Enter an integer between 1 and 100:  ");
        int ans = in.nextInt(); 
        return ans;
    }

}

public static void main(String[] args){
    new askForNum();
}

