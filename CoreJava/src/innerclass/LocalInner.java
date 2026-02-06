package innerclass;

class A 
{
	private String name = "Sanika";
	public void display()
	{
		System.out.println("Name is "+name);
		
		class ReAction
		{
			public void print()
			{
				System.out.println("Name is inner class "+name);
			}
		}
		ReAction r = new ReAction();
		r.print();
	}
}

public class LocalInner {

	public static void main(String[] args) {
		A a1 = new A();
		a1.display();

	}

}
