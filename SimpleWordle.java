
public class SimpleWordle {

    public static String checkGuess(String target, String guess) {
        char[] result = {'B', 'B', 'B', 'B', 'B'}; // Start by assuming all 5 are misses
        boolean[] used = new boolean[5];           // Tracks which target letters are already matched

        // 1. Find all GREENS first
        for (int i = 0; i < 5; i++) {
            if (guess.charAt(i) == target.charAt(i)) {
                result[i] = 'G';
                used[i] = true;
            }
        }

        // 2. Find all YELLOWS from the remaining letters
        for (int i = 0; i < 5; i++) {
            // Only check spots that aren't already Green
            if (result[i] != 'G') {
                for (int j = 0; j < 5; j++) {
                    if (!used[j] && guess.charAt(i) == target.charAt(j)) {
                        result[i] = 'Y';
                        used[j] = true; // Mark this letter used so it isn't counted twice
                        break;          // Stop looking once we find a match
                    }
                }
            }
        }

        return new String(result); // Turns the char array into a 5-letter String
    }

    public static void main(String[] args) {
        String colors = checkGuess("MAGGIE", "KATIE");
        System.out.println(colors); //tests names and stuff
}

