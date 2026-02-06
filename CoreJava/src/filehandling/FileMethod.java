package filehandling;

import java.io.File;

public class FileMethod {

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
			
			System.out.println("path of file : "+f1.getAbsolutePath());
			System.out.println("do we have read a data : "+f1.canRead());
			System.out.println("do we have write a data : "+f1.canWrite());
			System.out.println("length of character : "+f1.length());
			
			if(f1.delete())
			{
				System.out.println("file name "+f1.getName() +" is deleted");
			}
			else
			{
				System.out.println("Error occured during deletion");
			}
		} 
		catch (Exception e) 
		{
			System.out.println(e);
		}

	}

}
