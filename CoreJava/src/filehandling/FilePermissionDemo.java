package filehandling;

import java.io.File;

public class FilePermissionDemo {

	public static void main(String[] args) 
	{
		try 
		{
		   File f1 = new File("C:\\File data\\sample.txt");
		   
		   f1.setReadable(true);
		   //f1.setWritable(false);
		   //f1.setExecutable(true);
		   
		   System.out.println("Is file readable "+f1.canRead());
		   System.out.println("Is file writable "+f1.canWrite());
		   System.out.println("Is file Executable "+f1.canExecute());
		} 
		catch (Exception e) 
		{
			System.out.println(e);
		}

	}

}
