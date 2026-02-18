/*
Write a program that has the computer generate a random int value between 1 to 10 inclusive.
The program then asks the user to guess the number with a single guess.
The program displays the random number and then indicates if the users guess was high low or on the money!
Use the do while loop again to bulletproof the guess which must be an int from 1 to 10 inclusive.

 */


import java.util.Scanner;
import java.util.Random;

public class HighorLow {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random random = new Random();
        String trash;
        boolean validInput = false;

        do{
            int randomNumber = random.nextInt(10) + 1;
            System.out.print("Guess a number between 1 and 10: ");
            if (input.hasNextInt()) {
                int userGuess = input.nextInt();
                input.nextLine();
                if (userGuess < 1 || userGuess > 10) {
                    System.out.println("Invalid input, try again");
                    continue;
                }
                System.out.println("The random number was: " + randomNumber);
                if (userGuess < randomNumber){
                    System.out.println("user guess was low " + "user guess was: " + userGuess + " random number was: " + randomNumber);
                } else if (userGuess > randomNumber){
                    System.out.println("user guess was high " + "user guess was: " + userGuess + " random number was: " + randomNumber);
                } else {
                    System.out.println("user guess and random number are the same " + "user guess was: " + userGuess + " random number was: " + randomNumber);
                }
                validInput = true;
            } else {
                trash = input.nextLine();
                System.out.println("Invalid input, try again");
            }


        }while(!validInput);


    }
}
