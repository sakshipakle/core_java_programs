package innerclass;

class Demo
{
	public Demo()
	{
		System.out.println("Inside demo constructor");
		
		class Inner 
		{
			public void show()
			{
				System.out.println("Hello from local inner class");
			}
		}
		Inner  i = new Inner();
		i.show();
	}
}

public class InConstructor {

	public static void main(String[] args) 
	{
		Demo d = new Demo();

	}

}
