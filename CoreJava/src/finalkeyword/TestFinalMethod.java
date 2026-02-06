package finalkeyword;

class FinalTest
{
	final void display()
	{
		System.out.println("Final Method");
	}
}

public class TestFinalMethod 
{
	public void display()
	{
		System.out.println("Child class final Method");
	}

	public static void main(String[] args) {
		FinalTest f = new FinalTest();
		f.display();
		
		TestFinalMethod t = new TestFinalMethod ();
		t.display();

	}

}
