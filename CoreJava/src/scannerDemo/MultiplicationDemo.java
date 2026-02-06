package scannerDemo;

import java.util.Scanner;

public class MultiplicationDemo {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number :");
		int num1 = sc.nextInt(), num2 = sc.nextInt(), num3 = sc.nextInt();
		
		int Multiplication = num1*num2*num3;
		System.out.println("Cube of number :" +Multiplication);
		
		

	}

}
