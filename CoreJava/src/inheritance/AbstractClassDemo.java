package inheritance;

abstract class shape
{
	abstract void area();
}
class rectangle extends shape
{
	public void area()
	{
		int l=10, b=20;
		System.out.println("area is :"+(l*b));
	}
}
public class AbstractClassDemo {

	public static void main(String[] args) {
	shape s = new rectangle();
	s.area();
	}

}
