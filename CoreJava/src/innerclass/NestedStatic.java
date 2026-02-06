package innerclass;

class PrinMessage
{
	static String msg = "Hello from nested static";
	
	static class testNestedStatic
	{
		public void showMsg()
		{
			System.out.println("Message : "+msg);
		}
	}
}

public class NestedStatic {

	public static void main(String[] args) {
		// create a object of static nested
		
		PrinMessage.testNestedStatic test = new PrinMessage.testNestedStatic();
		test.showMsg();

	}

}
