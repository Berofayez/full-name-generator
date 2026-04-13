package com.pluralsight;

import java.util.Scanner;

public class FullNameApplication {
    static void main() {

        //Call the fullName function that return the full name
        String fullName = fullName();
        //display the full name
        System.out.println("Full name:" + fullName);

    }
    // fullName function take no parameters and return String of the full name
    static String fullName(){
        //instance scanner object
        Scanner scanner = new Scanner(System.in);

        System.out.println("Please enter your name");
        //Ask for the first name
        System.out.print("First name: ");
        String firstName = scanner.nextLine().trim(); // get the first name from the user

        System.out.print("Middle name: ");
        String middleName = scanner.nextLine().trim();

        System.out.print("Last name: ");
        String lastName = scanner.nextLine().trim();

        System.out.print("Suffix: ");
        String suffix = scanner.nextLine().trim();

        String fullName;

        if(middleName.isEmpty() && suffix.isEmpty()){
            fullName = firstName + " " + lastName;
        } else if (middleName.isEmpty()) {
            fullName = firstName + " "  + lastName + ", " + suffix;
        } else if (suffix.isEmpty()){
            fullName = firstName + " " + middleName + " " + lastName ;
        } else {
            fullName = firstName + " " + middleName + " " + lastName + ", " + suffix;
        }
        // return full name
        return fullName;
    }
}
