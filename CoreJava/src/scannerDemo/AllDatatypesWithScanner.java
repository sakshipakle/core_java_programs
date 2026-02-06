package scannerDemo;

import java.util.Scanner;

public class AllDatatypesWithScanner {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		//int
		System.out.println("Enter an integer :");
		int myInt = sc.nextInt()	;
		
		//long
		System.out.println("Enter a long number :");
		long myLong = sc.nextLong();
		
		//float
		System.out.println("Enter a float number :");
		float myFloat = sc.nextFloat();
		
		//double
		System.out.println("Enter a double number :");
		double myDouble = sc.nextDouble();
		
		//boolean
		System.out.println("Enter true or false :");
		boolean myBoolean = sc.nextBoolean();
		
		//char
		System.out.println("Enter a character :");
		char myChar = sc.next().charAt(0);
		
		//string
		sc.nextLine();
		System.out.println("Enter a String with spaces :");
		String myString = sc.nextLine();
		
		//output
		System.out.println();
		
		System.out.println("integer :"+myInt);
		System.out.println("Long :"+myLong);
		System.out.println("Float :"+myFloat);
		System.out.println("Double :"+myDouble);
		System.out.println("Boolean :"+myBoolean);
		System.out.println("Character :"+myChar);
		System.out.println("String :"+myString);
	} 

}
