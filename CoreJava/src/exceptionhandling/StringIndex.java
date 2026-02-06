package exceptionhandling;

public class StringIndex {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        try
        {
          	String a = "Java";
            System.out.println("print rhe character :"+a.charAt(5));
        }
        catch (Exception e) {
			System.out.println("Invalid String Index");
		}
        finally
        {
        	System.out.println("finally block executed");
        }
	}

}
