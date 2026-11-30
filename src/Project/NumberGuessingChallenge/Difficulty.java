package Project.NumberGuessingChallenge;

public class Difficulty {
    private final int minNumber;
    private final int maxNumber;
    private final int maxAttempts;

    public Difficulty(int minNumber, int maxNumber, int maxAttempts){
        if(minNumber > maxNumber || maxAttempts <= 0){
            throw new IllegalArgumentException("Invalid difficulty parameters");
        }
        this.minNumber = minNumber;
        this.maxNumber = maxNumber;
        this.maxAttempts = maxAttempts;
    }

    public int getMinNumber() {
        return minNumber;
    }

    public int getMaxNumber() {
        return maxNumber;
    }

    public int getMaxAttempts() {
        return maxAttempts;
    }

    public static Difficulty createDifficulty(String level){
        if (level == null) {
            throw new IllegalArgumentException("Level cannot be null");
        }

        level = level.toUpperCase();

        switch (level){
            case "EASY":
                return new Difficulty(1, 10, 5);

            case "MEDIUM":
                return new Difficulty(1, 50, 7);

            case "HARD":
                return new Difficulty(1, 100, 10);

            default:
                throw new IllegalArgumentException("Invalid input...");
        }
    }
}
