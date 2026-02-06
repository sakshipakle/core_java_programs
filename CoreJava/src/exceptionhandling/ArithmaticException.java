package exceptionhandling;

public class ArithmaticException {

	public static void main(String[] args) {
		int a = 10;
		int b = 0;
		
		try {
			int rev = a/b;
			System.out.println("Result is: "+rev);
		} catch (Exception e) {
			System.out.println(e);
		}
		System.out.println("Program executes successfully");

	}

}
