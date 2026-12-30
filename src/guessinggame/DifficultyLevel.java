package guessinggame;

public enum DifficultyLevel {
    EASY("Easy", 15),
    MEDIUM("Medium", 10),
    HARD("Hard", 7);

    private final String label;
    private final int maxGuesses;

    DifficultyLevel(String label, int maxGuesses) {
        this.label = label;
        this.maxGuesses = maxGuesses;
    }

    public String getLabel() {
        return label;
    }

    public int getMaxGuesses() {
        return maxGuesses;
    }

    @Override
    public String toString() {
        return label + " (" + maxGuesses + " guesses)";
    }
}
