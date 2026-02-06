package testabstraction;

abstract class Vehicles
{
	abstract void run();
	abstract void show();
	
	public void display()
	{
		System.out.println("Non-abstract method");
	}
}

class Car extends Vehicles
{
	public void run()
	{
		System.out.println("Bike is running");
	}
	public void show()
	{
		System.out.println("Bike is running");
	}
}

public class TestAbstract {

	public static void main(String[] args) {
		Vehicles v = new Car();
		v.display();
		v.run();

	}

}
