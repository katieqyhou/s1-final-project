public class WordlePlay {

   public void play() {
       WordleLogic wordle = new WordleLogic();
       WordleGraphics graphics = new WordleGraphics();


       for (int i = 0; i < 6; i++) {
           wordle.guessAgain();
           wordle.findGreens();
           wordle.findYellows();
           wordle.findGrays();

           graphics.updateRow(wordle.getGuess(), wordle.getBoard());


           System.out.print(wordle.getGuess() + ": ");
           System.out.println(wordle.getBoard());
           if ((wordle.getUpdatedSecret()).equals("_____")) {
               break;
           }
       }

       System.out.println(wordle.getUpdatedSecret());
       System.out.println(wordle.getGuess());

       if ((wordle.getUpdatedSecret()).equals("_____")) {
           System.out.println("Congratulations, you got the word! It was " + wordle.getSecret() + ".");
       } else {
           System.out.println("Out of guesses! The word was " + wordle.getSecret() + ".");
       }
   }
}





