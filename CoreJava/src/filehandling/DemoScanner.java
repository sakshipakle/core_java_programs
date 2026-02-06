package filehandling;

import java.util.Scanner;

public class DemoScanner {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner("Hello welcome to class");
		
		System.out.println("Enter a message : ");
		String msg = sc.nextLine();
		System.out.println("your message is : "+msg);
		
		String msg1 = sc.next();
        System.out.println("your message is : "+msg1);
		sc.close();
	}

}
