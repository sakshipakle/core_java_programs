package filehandling;

public class TestIO {

	public static void main(String[] args) {
		System.out.println("Enter a character:");
		// TODO Auto-generated method stub
        
       try 
       {
    	   int ch = System.in.read();
       System.out.println("u entered : "+(char)ch);
	   } 
       catch (Exception e) 
       {
		System.out.println(e);
	   }
       System.err.println("Testerror system");
	}

}
