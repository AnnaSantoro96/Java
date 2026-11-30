package Project.NumberGuessingChallenge;

public class GameTest {
    static void testVictory() throws GameAlreadyWonException, NoAttemptsLeftException {
        Game game1 = new Game("Anna", new Difficulty(1, 10, 5), 7);
        IO.println(game1.checkGuess(5));
        IO.println(game1.checkGuess(8));
        IO.println(game1.checkGuess(7));
        IO.println(game1.isWon());
        IO.println(game1.isGameOver());

        try {
            IO.println(game1.checkGuess(5));
        } catch (GameAlreadyWonException e) {
            IO.println(e.getMessage());
        } catch (NoAttemptsLeftException e) {
            IO.println(e.getMessage());
        }
        IO.println("Attempts used in game1: " + game1.getAttemptsUsed());
    }

    static void testNoAttemptsLeft() throws GameAlreadyWonException, NoAttemptsLeftException {
        Game game2 = new Game("Anna", new Difficulty(1, 10, 5), 7);
        IO.println(game2.checkGuess(5));
        IO.println(game2.checkGuess(5));
        IO.println(game2.checkGuess(5));
        IO.println(game2.checkGuess(5));
        IO.println(game2.checkGuess(5));
        boolean exceptionThrown = false;

        try {
            game2.checkGuess(5);
        } catch (NoAttemptsLeftException e) {
            exceptionThrown = true;
        }

        assertTrue(exceptionThrown);
        assertEquals(5, game2.getAttemptsUsed());
        assertTrue(game2.isGameOver());
    }

    static void constructorTest() throws GameAlreadyWonException, NoAttemptsLeftException {
        // Test difficulty null
        boolean exceptionThrown = false;

        try {
            new Game("Anna", null);
        } catch (IllegalArgumentException e) {
            exceptionThrown = true;
        }

        assertTrue(exceptionThrown);

// Test nome vuoto
        exceptionThrown = false;

        try {
            new Game("", new Difficulty(1, 10, 5), 7);
        } catch (IllegalArgumentException e) {
            exceptionThrown = true;
        }

        assertTrue(exceptionThrown);
    }

    static void testInvalidGuess() throws GameAlreadyWonException, NoAttemptsLeftException{
        Game game = new Game("Anna", new Difficulty(1, 10, 5));
        boolean exceptionThrown = false;

        try {
            game.checkGuess(15);
        } catch (IllegalArgumentException e) {
            IO.println(e.getMessage());
            exceptionThrown = true;
        }

       assertTrue(exceptionThrown);
      assertTrue(game.getAttemptsUsed() == 0);
    }

    static void assertTrue(boolean condition) {
        if(condition){
            IO.println("TEST PASSED");
        }else{
            IO.println("TEST FAILED");
        }
    }

    static void assertEquals(int expected, int actual) {
        if(expected == actual){
            IO.println("TEST PASSED");
        }else{
            IO.println("TEST FAILED - Expected: " + expected
                    + ", Actual: " + actual);
        }
    }

    static void main() throws GameAlreadyWonException, NoAttemptsLeftException {
        //TEST INCREMENT ATTEMPTS
       testInvalidGuess();

        //TEST VICTORY
        testVictory();

        // NoAttemptsLeftException TEST
        testNoAttemptsLeft();

        //COSTRUCTOR TEST
        constructorTest();
    }
}
