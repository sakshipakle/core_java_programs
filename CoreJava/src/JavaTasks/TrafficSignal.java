package JavaTasks;

import java.util.Scanner;

public class TrafficSignal {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the traffic signal light between(Red | Green | Yellow ):");
		String color =sc.nextLine();
		
		if(color.equals("red"))
		{
			System.out.println("Stop");
		}
		else if(color.equals("Green"))
		{
			System.out.println("Go");
		}
		else if(color.equals("Yellow"))
		{
			System.out.println("Redy to Go");
		}
		else
		{
			System.out.println("Please choose from these colors");
		}
	}

}
