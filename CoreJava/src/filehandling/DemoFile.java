package filehandling;

import java.io.File;

public class DemoFile {

	public static void main(String[] args) 
	{
		try 
		{
			File f1 = new File("C:\\File data\\sample.txt");
			
			if(f1.createNewFile())
			{
				System.out.println("file name "+f1.getName() +" is created");
			}
			else
			{
				System.out.println("File already exists");
			}
		} 
		catch (Exception e) 
		{
			System.out.println(e);
		}

	}

}
