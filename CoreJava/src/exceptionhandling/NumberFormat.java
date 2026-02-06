package exceptionhandling;

public class NumberFormat {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        try
        {
        	    String s = "abc";
            int num = Integer.parseInt(s);
        }
        catch (Exception e) {
			System.out.println("Invalid number format");
		}
	}

}
