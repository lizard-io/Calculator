package org.example;

import java.util.Scanner;

public class ExampleIfString {
    public static void main(String[] args) {
        //Ask the user what their favorite color is
        //If it's red or blue then we'll say those are awesome colors
        //If it's orange then we'll say That's cool
        //if it's purple, that is a royal color
        //Otherwise say nothing special

        Scanner scanner = new Scanner(System.in);

        System.out.println("What is your favorite color?");

        String color = scanner.nextLine();

        //With strings, we CANNOT use ==
        //Equals() or EqualsIgnoreCase()

        if (color.equalsIgnoreCase("Red") ||
                color.equalsIgnoreCase("Blue")){
            System.out.println("Those are awesome colors");
        }
        else if (color.equalsIgnoreCase("Orange")){
            System.out.println("That's cool");
        }
        else if(color.equalsIgnoreCase("Purple")){
            System.out.println("That's a royal color");
        }
        else{
            System.out.println("Nothing special");
        }
    }
}
