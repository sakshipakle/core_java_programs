package inheritance;

interface A
{
	public void A();
}
interface B
{
	public void B();
}
class C
{
	public void C()
	{
		System.out.println("Showing C");
	}
}
class D extends C implements A, B
{
	public void A()
	{
		System.out.println("Showing A");
	}
	public void B()
	{
		System.out.println("Showing B");
	}
	public void D()
	{
		System.out.println("Showing D");
	}
}

public class HybridInheritance1 {

	public static void main(String[] args) {
		
		D d1 = new D();
		d1.A();
		d1.B();
		d1.C();
		d1.D();
	}

}
