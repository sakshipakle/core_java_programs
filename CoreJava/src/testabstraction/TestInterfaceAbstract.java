package testabstraction;

interface Shape
{
	public void draw();
	public void display();
	
	default void run()
	{
		System.out.println("default method");
	}
}

class Circle implements Shape
{
	public void draw()
	{
		System.out.println("Drawing circle");
	}
	public void display()
	{
		System.out.println("Display circle");
	}
	public void square()
	{
		System.out.println("Drawing square");
	}
}

public class TestInterfaceAbstract {

	public static void main(String[] args) {
		Shape s = new Circle();
		s.draw();
		s.display();
		s.run();
		
		Circle c = new Circle();
		c.square();
		

	}

}
