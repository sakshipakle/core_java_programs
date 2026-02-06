package finalkeyword;

final class A
{
	public void print()
	{
		System.out.println("final class called");
	}
}

public class TestFinalClass {

	public static void main(String[] args) {
		A a=new A();
		a.print();
	}

}
