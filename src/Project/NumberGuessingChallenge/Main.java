package Project.NumberGuessingChallenge;

import java.util.Scanner;

public class Main {
    static void displayMenu(){
        IO.println("NUMBER GUESSING CHALLENGE");
        IO.println("1. Start New Game");
        IO.println("2. Select Difficulty");
        IO.println("3. View Statistics");
        IO.println("4. View Game History");
        IO.println("5. Reset Statistics");
        IO.println("0. Exit");
        IO.println("Select an option:");
    }
    static void main() {
        Scanner in = new Scanner(System.in);
        int value = -1;
        boolean isRunning = true;
        Difficulty selectedDifficulty = null;

        do {
            displayMenu();

            if(!in.hasNextInt()){
                IO.println("Incorrect input...");
                in.nextLine();
                continue;
            }

            value = in.nextInt();
            in.nextLine();

            if(value == 0){
                IO.println("Exit...");
                isRunning = false;
            }

            if (value < 0 || value > 5){
                IO.println("Incorrect value");
                continue;
            }

            switch (value){
                case 1:
                    if(selectedDifficulty == null){
                        IO.println("Please select a difficulty first!");
                    }else {
                        IO.println("Start new game");
                    }
                    break;

                case 2:
                    IO.println("Enter a Difficulty\nEASY - MEDIUM - HARD");
                    String difficulty = in.nextLine().toUpperCase().trim();

                    while (difficulty.isBlank()){
                        IO.println("Invalid difficulty");
                        IO.println("Enter the difficulty");
                        difficulty = in.nextLine().toUpperCase().trim();
                    }

                    try {
                        selectedDifficulty = Difficulty.createDifficulty(difficulty);
                        IO.println("Difficulty selected: " + difficulty);
                    }catch (IllegalArgumentException e){
                        IO.println("Error: " + e.getMessage());
                    }
                    break;

                case 3:
                    IO.println("View Statistics");
                    break;

                case 4:
                    IO.println("View Game History");
                    break;

                case 5:
                    IO.println("Reset Statistics");
                    break;

                default:
                    IO.println("System error...");
                    break;
            }
        }while(isRunning);
    }
}
