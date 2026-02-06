package inheritance;

class Addition1
{
	public void add(int a, int b)
	{
		System.out.println("Adding : "+(a+b));
	}
}
class Test extends Addition1
{
	 @Override
	
		public void add(int a, int b)
		{
			System.out.println("Addition: "+(a+b));
		}
}

public class MethodOverriding1 {

	public static void main(String[] args) {
		Addition1 a1 = new Test();
		a1.add(10, 20);

	}

}
