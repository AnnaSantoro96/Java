package JavaBase.GuessTheNumber;

import java.util.Random;
import java.util.Scanner;

public class GuessTheNumber {
    static void main() {
        Random random = new Random();
        int value = random.nextInt(10) + 1;
        boolean found = false;
        Scanner in = new Scanner(System.in);

        for(int i = 1; i <= 5 ; i++){
            IO.println("Attempt " + i + " of 5");
            IO.println("Enter the value to guess:");
            int guess;

            while (true) {
                if (in.hasNextInt()) {
                    guess = in.nextInt();

                    if (guess <= 0 || guess > 10) {
                        IO.println("Invalid number! Enter a value between 1 and 10.");
                    } else {
                        break;
                    }

                } else {
                    IO.println("Invalid input...");
                    in.next();
                }
            }


            if(guess == value){
                IO.println("Correct value!");
                found = true;
                break;
            }else if(guess > value){
                IO.println("Value to high, try again...");
            } else {
                IO.println("Value to low, try again...");
            }
        }

            if(!found){
                IO.println("Ended possibilities...");
                IO.println("The value is: " + value);
            }

    }
}
