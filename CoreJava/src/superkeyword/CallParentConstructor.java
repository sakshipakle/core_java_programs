package superkeyword;

class Vechicle
{
	public Vechicle(int x)
	{
		System.out.println("parent class constructor");
	}
}

class Car extends Vechicle
{
	public Car()
	{
		super(10);
		System.out.println("child class constructor");
	}
}

public class CallParentConstructor {

	public static void main(String[] args) {
		Car a = new Car();

	}

}
