package Project.NumberGuessingChallenge;

import java.util.Random;

public class Game {
    private String playerName;
    private int secretNumber;
    private int attemptsUsed;
    private Difficulty difficulty;
    private boolean won;

    public Game(String playerName, Difficulty difficulty, int secretNumber){
        setPlayerName(playerName);
        setDifficulty(difficulty);
        attemptsUsed = 0;
        won = false;

        if(secretNumber < difficulty.getMinNumber() || secretNumber > difficulty.getMaxNumber()){
            throw new IllegalArgumentException("Invalid secret number");
        }
        this.secretNumber = secretNumber;
    }

    public Game(String playerName, Difficulty difficulty){
        this(playerName, difficulty,generateSecretNumber(difficulty));
    }

    private static int generateSecretNumber(Difficulty difficulty){
        if(difficulty == null){
            throw new IllegalArgumentException("Invalid difficulty");
        }
        return new Random().nextInt(difficulty.getMaxNumber() - difficulty.getMinNumber() + 1) + difficulty.getMinNumber();
    }

    public String getPlayerName() {
        return playerName;
    }

    public void setPlayerName(String playerName) {
        if(playerName == null || playerName.isBlank()){
            throw new IllegalArgumentException("Invalid name");
        }
        this.playerName = playerName;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public int getAttemptsUsed() {
        return attemptsUsed;
    }

    public int getMaxAttempts(){
        return difficulty.getMaxAttempts();
    }

    public void setDifficulty(Difficulty difficulty) {
        if(difficulty == null){
            throw new IllegalArgumentException("Invalid difficulty");
        }
        this.difficulty = difficulty;
    }

    public int checkGuess(int guess) throws NoAttemptsLeftException, GameAlreadyWonException {
        if(isWon()){
            throw new GameAlreadyWonException("Game already Won");
        }

        if (!hasAttemptsLeft()) {
            throw new NoAttemptsLeftException("No attempts left");
        }

        if(guess < difficulty.getMinNumber() || guess > difficulty.getMaxNumber()){
            throw new IllegalArgumentException("Invalid number");
        }

            attemptsUsed++;

        if(guess > secretNumber){
            return 1;
        }

        if(guess < secretNumber){
            return -1;
        }

        won = true;
        return 0;
    }

    public boolean hasAttemptsLeft() {
      return attemptsUsed < difficulty.getMaxAttempts();
    }

    public boolean isWon(){
        return won;
    }

    public boolean isGameOver(){
        return (isWon() || !hasAttemptsLeft());
    }
}
