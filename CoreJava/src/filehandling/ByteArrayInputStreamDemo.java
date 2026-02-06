package filehandling;

import java.io.ByteArrayInputStream;

public class ByteArrayInputStreamDemo {

	public static void main(String[] args) 
	{
		try 
		{
			byte buf[] = {35, 36, 37, 38, 34};
			
			ByteArrayInputStream bout = new ByteArrayInputStream(buf);
			
			int k=0;
			
			while((k=bout.read())!= -1)
					{
				       char ch = (char)k;
				       
				       System.out.println("Ascii value of characters is : "+k +" special character is : "+ch);
					}
		} 
		catch (Exception e) 
		{
			System.out.println(e);
		}

	}

}
