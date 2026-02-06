package exceptionhandling;

public class MultipleCatchBlock {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        
		System.out.println("Welcome to exception");
		try 
		{
			int a[]= new int[4];
			a[3]=20/10;
			
			String n = null;
			System.out.println(n.length());
		} 
		catch (ArithmeticException e) 
		{
			System.out.println(e);
			System.out.println("can not divisible by zero");
		}
		catch (ArrayIndexOutOfBoundsException e) 
		{
			System.out.println(e);
			System.out.println("invalid array index");
		}
		catch (Exception e) 
		{
			System.out.println(e);
		}
		System.out.println("rest of code");
	}

}
