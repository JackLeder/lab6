/*
Write a program that asks the user to input (should all be type double):
•	The number of gallons of gas in the tank
•	The fuel efficiency in miles per gallon
•	The price of gas per gallon
Again, use a do while loop structure for each variable (3 here!)
Then, print:
•	the cost to drive 100 miles and
•	how far the car can go with a full tank of gas.

 */

import java.util.Scanner;

public class FuelCosts {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String trash;
        boolean validInput = false;
        double gallons;
        double FuelefficentyPerGallon;
        double pricePerGallon;

        do {
            System.out.print("Enter Gallons of Gas in tank: ");
            if (input.hasNextDouble()) {
                gallons = input.nextDouble();
                input.nextLine();
            }
            else{
                trash = input.nextLine();
                input.nextLine();
                System.out.println("invalid input, try again");
                continue;
            }
            System.out.print("Enter Fuel efficenty in miles per gallon: ");
            if (input.hasNextDouble()) {
                FuelefficentyPerGallon = input.nextDouble();
                input.nextLine();
            }
            else{
                trash = input.nextLine();
                input.nextLine();
                System.out.println("invalid input, try again");
                continue;
            }
            System.out.print("Enter price of gas per gallon: ");
            if (input.hasNextDouble()) {
                pricePerGallon = input.nextDouble();
                input.nextLine();
            }
            else{
                trash = input.nextLine();
                input.nextLine();
                System.out.println("invalid input, try again");
                continue;
            }
            double costToDrive100Miles = (100 / FuelefficentyPerGallon) * pricePerGallon;
            double distanceWithFullTank = gallons * FuelefficentyPerGallon;
            System.out.println("The cost to drive 100 miles is: $" + costToDrive100Miles);
            System.out.println("The distance the car can go with a full tank of gas is: " + distanceWithFullTank + " miles");
            validInput = true;


        }while (!validInput);

    }
}
