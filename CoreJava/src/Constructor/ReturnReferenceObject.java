package Constructor;

class A
{
	A getA()
	{
		return this;
	}
	
	public void message()
	{
		System.out.println("Welcome in this keyword");
	}
}

public class ReturnReferenceObject {

	public static void main(String[] args) {
		new A().getA().message();
	}

}
