package innerclass;

class AA
{
	interface Showable
	{
		public void show();
	}
}

public class NestedInterface implements AA.Showable 
{
	public void show()
	{
		System.out.println("Nested interface");
	}

	public static void main(String[] args) {
		AA.Showable s1 = new NestedInterface();
		s1.show();

	}

}
