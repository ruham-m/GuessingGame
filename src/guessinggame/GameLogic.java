package guessinggame;

import java.util.Random;

public class GameLogic {

    public enum Result { WIN, TOO_LOW, TOO_HIGH, LOST, INVALID }

    public static class GuessResponse {
        public final Result result;
        public final String hint;
        public final String proximity;
        public final int guessesUsed;
        public final int guessesLeft;
        public final String award;

        GuessResponse(Result r, String h, String p, int used, int left, String a) {
            this.result = r;
            this.hint = h;
            this.proximity = p;
            this.guessesUsed = used;
            this.guessesLeft = left;
            this.award = a;
        }
    }

    private static final int MIN = 1;
    private static final int MAX = 1000;

    private final Random random = new Random();
    private int secret;
    private int guessesUsed;
    private DifficultyLevel level;
    private boolean gameOver;

    public GameLogic(DifficultyLevel level) {
        startNewGame(level);
    }

    public final void startNewGame(DifficultyLevel level) {
        this.level = level;
        this.secret = random.nextInt(MAX - MIN + 1) + MIN;
        this.guessesUsed = 0;
        this.gameOver = false;
    }

    public int getMin() { return MIN; }
    public int getMax() { return MAX; }
    public int getSecret() { return secret; }
    public int getGuessesUsed() { return guessesUsed; }
    public int getGuessesLeft() { return level.getMaxGuesses() - guessesUsed; }
    public DifficultyLevel getLevel() { return level; }
    public boolean isGameOver() { return gameOver; }

    public GuessResponse submitGuess(String input) {
        if (gameOver) {
            return new GuessResponse(Result.INVALID,
                    "The game is over. Press Replay to start a new round.",
                    "", guessesUsed, getGuessesLeft(), null);
        }
        int g;
        try {
            g = Integer.parseInt(input.trim());
        } catch (Exception e) {
            return new GuessResponse(Result.INVALID,
                    "Please enter a whole number.", "", guessesUsed, getGuessesLeft(), null);
        }
        if (g < MIN || g > MAX) {
            return new GuessResponse(Result.INVALID,
                    "Number must be between " + MIN + " and " + MAX + ".",
                    "", guessesUsed, getGuessesLeft(), null);
        }

        guessesUsed++;
        int left = getGuessesLeft();
        int diff = Math.abs(g - secret);
        String proximity = proximityFor(diff);

        if (g == secret) {
            gameOver = true;
            String award = AwardsManager.getAward(guessesUsed);
            return new GuessResponse(Result.WIN,
                    "Correct! The number was " + secret + ".",
                    proximity, guessesUsed, left, award);
        }
        if (left <= 0) {
            gameOver = true;
            return new GuessResponse(Result.LOST,
                    "Out of guesses. The number was " + secret + ".",
                    proximity, guessesUsed, 0, null);
        }
        String dir = (g < secret) ? "higher" : "lower";
        Result r = (g < secret) ? Result.TOO_LOW : Result.TOO_HIGH;
        return new GuessResponse(r,
                "Try " + dir + ". " + proximity,
                proximity, guessesUsed, left, null);
    }

    private String proximityFor(int diff) {
        if (diff <= 10)  return "You are VERY close.";
        if (diff <= 50)  return "You are close.";
        if (diff <= 150) return "You are getting warm.";
        if (diff <= 300) return "Still far.";
        return "Very far.";
    }
}
