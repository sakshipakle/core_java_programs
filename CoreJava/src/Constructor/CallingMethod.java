package Constructor;

class CallMethod
{
	public void display()
	{
		this.show();
		System.out.println("Hello from display");
	}
	
	public void show()
	{
		
		System.out.println("Hello from show");
	}
}

public class CallingMethod {

	public static void main(String[] args) {
		CallMethod m = new CallMethod();
		m.display();

	}

}
