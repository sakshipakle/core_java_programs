package Constructor;

class CallParameterMethod
{
	public void display(int b)
	{
		
		System.out.println("Hello from display : "+b);
	}
	
	public void show(int a)
	{
		this.display(a);
		System.out.println("Hello from show : "+a);
	}
}

public class CallParameterizedMethod {

	public static void main(String[] args) {
		CallParameterMethod m = new CallParameterMethod();
		m.show(10);
		
		CallParameterMethod m1 = new CallParameterMethod();
		m.show(20);
		


	}

}
