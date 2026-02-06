package filehandling;

import java.util.Scanner;

public class TestHasMethod {

	public static void main(String[] args) {
		Scanner sc = new Scanner("My age is 23.000 years");
		
		while(sc.hasNext())
		{
			if(sc.hasNextDouble())
			{
				System.out.println(sc.next());
			}
			else
			{
				sc.next();
			}
		}
	}

}
