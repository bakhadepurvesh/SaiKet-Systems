package CalculatorApplication;

// Import Scanner for taking user input
import java.util.Scanner;

public class CalculatorApp {
	
	// Program execution starts from main method
	public static void main(String[]args){
		// Calling method to display calculator menu
		CalculatorApp.viewAll();
	}

	// Scanner object to read input from user
	static Scanner sc = new Scanner(System.in);

	// Variables to store numbers entered by user
	static int numOne;
	static int numTwo;

	// Variable to store user choice
	static int choice;
	 
	// Method that contains menu and main calculator logic
	public static void viewAll() {
		 
	    do {
		 
	        // Display calculator menu
	        System.out.println("Calculator Menu");
	        System.out.println("1.Addition");
	        System.out.println("2.Subtraction");
	        System.out.println("3.Multiplication");
	        System.out.println("4.Division");
	        System.out.println("5.Exit");
	        System.out.println("*******");

	        // Ask user to choose an option
	        System.err.println("Choose an Option: ");
	        choice = sc.nextInt();
	 
	        // Take numbers only if a valid operation is selected
	        if(choice>=1 && choice<=4){	  

	            // Read first number
	            System.out.println("Enter the first Number :");
	            numOne= sc.nextInt();

	            // Read second number
	            System.out.println("Enter the Second Number :");
	            numTwo = sc.nextInt();

	            // Perform operation based on user choice
	            switch(choice){
	                case 1:
	                    CalculatorApp.add(); // Addition operation
	                    break;
	                case 2:
	                    CalculatorApp.subtract(); // Subtraction operation
	                    break;
	                case 3:
	                    CalculatorApp.multiply(); // Multiplication operation
	                    break;
	                case 4:
	                    CalculatorApp.division(); // Division operation
	                    break;
	                case 5:
	                    System.out.println("Calculator Closed");
	                    break;
	                default :
	                    // Handle invalid choice
	                    System.out.println("Invalid Choice Enter Please Enter Correct Choice");
	            }
	        }
	        // Exit option selected
	        else if(choice==5) {
	            System.out.println("Exit");
	        }

	    // Repeat menu until user chooses Exit
	    }while(choice!=5);
	}	

	// Method to perform addition
	public static void add() {
	    int addition = numOne+numTwo;
	    System.err.println("addition of Two Number"+"="+addition);
	}
    
	// Method to perform subtraction
	public static void subtract() {
	    int subtract = numOne-numTwo;
	    System.err.println("substract of Two Number"+"="+subtract);
	}
    
	// Method to perform multiplication
	public static void multiply() {
	    int multiply = numOne*numTwo;
	    System.err.println("multiply of Two Number"+"="+multiply);
	}
    
	// Method to perform division
	public static void division() {
	    // Check for division by zero
	    if(numTwo==0){
	        throw new ArithmeticException("Can't Divide By Zero");
	    }
	    int div =numOne/numTwo;
	    System.err.println("division of Two Number"+"="+div);	
	}	 
}
