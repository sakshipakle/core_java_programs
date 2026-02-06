package JavaTasks;

import java.util.Scanner;

public class BloodDonation {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter your age");
		int age = sc.nextInt();
		
		System.out.println("Enter your weight");
		int weight = sc.nextInt();
		
		if(age>=18)
		{
			if(weight>=50)
			{
				System.out.println("Eligible for Donating Blood");
			}
		}
		
		

	}

}
