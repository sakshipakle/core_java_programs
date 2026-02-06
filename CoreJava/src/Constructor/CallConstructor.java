package Constructor;

class ConstructorCallTest
{
	public ConstructorCallTest()
	{
		this(20);
		System.out.println("default constructor");
	}
	public ConstructorCallTest(int id)
	{
		
		System.out.println("parameterized constructor : "+id);
	}
}

public class CallConstructor {

	public static void main(String[] args) {
		ConstructorCallTest c = new ConstructorCallTest();
		

	}

}
