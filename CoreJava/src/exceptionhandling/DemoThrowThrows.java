package exceptionhandling;

public class DemoThrowThrows 
{
	static void withdrow(int balance, int amount) throws Exception
	{
		if(amount>balance)
		{
			throw new Exception("Insufficient balance");
		}
		
		System.out.println("please collect your cash");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			withdrow(50000, 70000);
		} catch (Exception e) {
			System.out.println(e);
		}
		System.out.println("rest of code");
	}

}
