package testabstraction;

interface  MyInterface
{
	static void teststatic()
	{
		System.out.println("static method called");
	}
	private void testprivate()
	{
		System.out.println("private method called");
	}
	default void testdefault()
	{
		System.out.println("default method called");
	}
	public void display();
}

class MyClass implements MyInterface
{
	public void display()
	{
		System.out.println("display method called");
	}
}

public class InterfaceMethods {

	public static void main(String[] args) {
		MyInterface m = new MyClass();
		m.testdefault();
		m.display();
	}

}
