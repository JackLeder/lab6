/*
Write a program that asks the user for the lengths of the sides of a rectangle. Again, loop the input until it is valid.
Note: Only two measures here, the Width and the Height should be doubles…
Testing: use some simple values to confirm that the calculations are correct.
Then print
•	The area and perimeter of the rectangle
•	The length of the diagonal (use the Pythagorean theorem

 */

import java.util.Scanner;
public class RectangleInfo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String trash;
        boolean validInput = false;
        double width;
        double height;

        do {
            System.out.print("Enter the width of the rectangle: ");
            if (input.hasNextDouble()) {
                width = input.nextDouble();
                input.nextLine();
            }
            else{
                trash = input.nextLine();
                System.out.println("invalid input, try again");
                input.nextLine();
                continue;
            }
            System.out.print("Enter the height of the rectangle: ");
            if (input.hasNextDouble()) {
                height = input.nextDouble();
                input.nextLine();
            }
            else{
                trash = input.nextLine();
                System.out.println("invalid input, try again");
                input.nextLine();
                continue;
            }

            double area = width * height;
            System.out.println("The area of the rectangle is: " + area);
            double perimeter = 2 * (width + height);
            System.out.println("The perimeter of the rectangle is: " + perimeter);
            double diagonal = Math.sqrt(width * width + height * height);
            System.out.println("The length of the diagonal is: " + diagonal);
            validInput = true;

        }while(!validInput);

    }
}
