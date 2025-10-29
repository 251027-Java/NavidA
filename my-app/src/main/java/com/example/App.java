package com.example;
import java.util.Scanner;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        /* 
        // numerical types
        // declare a variable by type and name,
        // initialize a variable by assigning a value

        
        int myInt = 34; // integer values
        double myDouble; // decimal values
        myDouble = 34.5;
        
        myInt = 35;

        // Operators (mathmatical : -, +, *, /, %)
        myInt = 34 - 35;

        // Logical / comparison operators: >, <, ==, >=, <=, !=
        boolean myBool = myDouble > myInt;
        // boolean can store True or False

        myBool =  true;
        myBool = false;

        float; // floating point decimal
        long; // BIG integer values
        short; // small integer values
        byte; // REALLY small integer values

        // non-numberical types
        char; // characters (letters, numbers, punctuation, etc)
        String; // an array of characgers (ie: words, sentences, etc)
        boolean; // true/false value
        void; // seen mostly as a return type, denotes a nothing
        null; // its not a zero, it's an absence of value


        // Control flow covers all of the keywords and functionality that allow an application
        // to make a decision, and act on it without us providing additional input

        // if, else if, else
        // switch, case
        // for, while, do while
        // exception handling with try, catch

        // pseudo-code - describe the logic of your plan, don't worry about the exact syntax

        // initialize a boolean
        myBool = false;

        // make a choise based on the boolean
        
        // if it's true, do A
        if(myBool == true) {
            System.out.println("myBool was true");
        } else {
            // if it's false, do B
            System.out.println("Bool was false");
        }
        */
    
        Scanner scan = new Scanner(System.in);
        
        char grade;
        int numericalGrade;

        System.out.println("Enter your numerical grade:");
        try {
            numericalGrade = scan.nextInt();
        } catch (Exception e) {
            System.out.println("You did not enter a number");
            numericalGrade = 0;
        }
        scan.close();

        if (numericalGrade >= 90 && numericalGrade <= 100) {
            grade = 'A';
            System.out.println("Your grade is: " + grade);
        } else if (numericalGrade >= 80 && numericalGrade < 90) {
            grade = 'B';
            System.out.println("Your grade is: " + grade);
        } else if (numericalGrade >= 70 && numericalGrade < 80) {
            grade = 'C';
            System.out.println("Your grade is: " + grade);
        } else if (numericalGrade >= 60 && numericalGrade < 70) {
            grade = 'D';
            System.out.println("Your grade is: " + grade);
        } else if (numericalGrade < 60) {
            grade = 'F';
            System.out.println("Your grade is: " + grade);
        }
    }
}
