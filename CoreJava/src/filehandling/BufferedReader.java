package filehandling;

import java.io.FileReader;
import java.io.Reader;

public class BufferedReader {

	public static void main(String[] args) 
	{
		try 
		{
			Reader r = new FileReader("output1.txt");
			java.io.BufferedReader br = new java.io.BufferedReader(r);
			
			int d;
			while((d=br.read())!=-1)
			{
				System.out.print((char)d);
			}
			br.close();
			r.close();
		} 
		catch (Exception e) 
		{
			System.out.println(e);
		}
	}

}
