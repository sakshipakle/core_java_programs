package innerclass;

class Animal 
{
	public void sound()
	{
		System.out.println("Animal makes Sound");
	}
}

public class DemoAnonymousClass {

	public static void main(String[] args) {
		Animal a = new Animal()
		{
			public void sound()
			{
				System.out.println("Dog barks");
			}
		};
		a.sound();

	}

}
