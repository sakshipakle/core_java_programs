package filehandling;

import java.io.FileWriter;
import java.io.Writer;

public class BufferedWriter {

	public static void main(String[] args) 
	{
		try 
		{
			Writer w = new FileWriter("output1.txt");
			java.io.BufferedWriter bw = new java.io.BufferedWriter(w);
			
			String content = "I have a pen\n";
			
			w.write(content);
			bw.append("I like to live in pune");
			bw.close();
			
			System.out.println("Write successful");
		} 
		catch (Exception e) 
		{
			System.out.println(e);
		}

	}

}
