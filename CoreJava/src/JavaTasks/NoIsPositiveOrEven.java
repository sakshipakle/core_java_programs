package JavaTasks;

import java.util.Scanner;

public class NoIsPositiveOrEven {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number:");
		int no = sc.nextInt();
		
		if(no>=0 && no%2==0)
		{
			System.out.println("No is Even and Positive");
		}
		else 
		{
			System.out.println("No is Odd and Negative");
		}
	}

}
