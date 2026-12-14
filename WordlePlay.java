public class WordlePlay {


   public void play(){
       WordleLogic wordle = new WordleLogic(); //set secret, guess
       for (int i = 0; i < 6; i++){
           //ask for input, set that as "guess" of the object we r in
           wordle.guessAgain();
           wordle.findGreens();
           wordle.findYellows();
           wordle.findGrays();
          
           System.out.print(wordle.getGuess() + ": ");
           System.out.println(wordle.getBoard());
           if((wordle.getUpdatedSecret()).equals("_____"))
               break;
       }
       System.out.println(wordle.getUpdatedSecret());
       System.out.println(wordle.getGuess());
       System.out.println(wordle.getSecret());
   }
}



