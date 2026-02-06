package inheritance;

interface shape1
{
	void area();
}
class circle implements shape1
{
	public void area()
	{
		int r=5;
		System.out.println("Area of circle : "+3.14*r*r);
	}
}

public class InterfaceDemo {

	public static void main(String[] args) {
		shape1 s1 = new circle();
		s1.area();

	}

}
