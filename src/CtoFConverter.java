/*
A program that converts an inputted temperature in C and provides the equivalent temperature in F. (Hint: Google is your friend! Given C, solve for F.) Again, check for a valid input value and only respond with the F value if you got it, otherwise loop until you do.
Testing: Three conditions: Bad Input, then test for the known freezing and boiling points.
Paste a screenshot or output window copy of INTELLIJ documenting your program test run(s) here.

 */
import java.util.Scanner;


public class CtoFConverter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String trash;
        boolean validInput = false;
        double celsius;
        double fahrenheit;

        do {
            System.out.println("eneter tempature in celceus to convert to fahrenheit");
            if (input.hasNextDouble()) {
                celsius = input.nextDouble();
                fahrenheit = (celsius * 9/5) + 32;
                System.out.println(celsius + " degrees celsius is equal to " + fahrenheit + " degrees fahrenheit");
                validInput = true;
                continue;

            }
            else{
                trash = input.nextLine();
                input.nextLine();
                System.out.println("invalid input, try again");
                continue;
            }

        }while (!validInput);


    }
}
