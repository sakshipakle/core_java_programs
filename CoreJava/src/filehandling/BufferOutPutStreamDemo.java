package filehandling;

import java.io.BufferedOutputStream;
import java.io.FileOutputStream;


public class BufferOutPutStreamDemo {

	public static void main(String[] args) 
	{
		try 
		{
			FileOutputStream fout = new FileOutputStream("C:\\File data\\test.txt");
			BufferedOutputStream bout = new BufferedOutputStream(fout);
			
			String s ="Welcome to buffered stream";
			byte b[] = s.getBytes();
			
			bout.write(b);
			bout.flush();
			bout.close();
			fout.close();
		} 
		catch (Exception e) 
		{
			System.out.println(e);
		}
		System.out.println("File write Success...");
	}

}
