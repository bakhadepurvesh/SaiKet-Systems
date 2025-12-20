// package name should be lower case
package TemperatureConverter;

import java.util.Scanner;

public class TemperatureConverterApp {
	
	public static void main(String[]args) {
	int choice;
	do {	
	Scanner sc = new Scanner(System.in);

	System.out.println("Temperature Converter");
	System.out.println("1. Celsius to Fahrenheit");
	System.out.println("2. Fahrenheit to Celsius");
	System.out.print("Choose an option: ");

    choice = sc.nextInt();
	
	System.out.print("Enter the temperature: ");
	double temp = sc.nextDouble();

	if(choice==1) {
		 double fahrResult = (temp * 9/5)+32;
		 System.err.println("The Fahrenheit"+fahrResult);
	}
	else if(choice ==2){
		 double celsiusResult = (temp - 32)*5/9;
		 System.out.println("The Celsius"+celsiusResult);
	}
	else {
		System.out.println("Invalid Choice");
	}
	}while(choice!=3);
	
	}
    
}
//Celsius to Fahrenheit: F = (C * 9/5) + 32
//Fahrenheit to Celsius: C = (F - 32) * 5/9