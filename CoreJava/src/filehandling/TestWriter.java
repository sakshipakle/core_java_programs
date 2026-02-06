package filehandling;

import java.io.FileWriter;
import java.io.Writer;

public class TestWriter {

	public static void main(String[] args) 
	{
		try 
		{
			Writer w = new FileWriter("output.txt");
			
			String content = "I like Pune";
			
			w.write(content);
			w.append("\nI like travel in India");
			w.close();
			System.out.println("write successful");
		} 
		catch (Exception e) 
		{
			System.out.println(e);
		}

	}

}
