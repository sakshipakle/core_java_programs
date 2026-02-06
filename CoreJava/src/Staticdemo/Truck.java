package Staticdemo;

public class Truck 
{
	int speed;
	
	public Truck()
	{
		System.out.println("Speed of truck is: "+speed);
		
		System.out.println("Constructor executed....");
	}
	{
		speed=80;
		System.out.println("Instance initializer block executed....");
	}

	public static void main(String[] args) {
		Truck t = new Truck();
		Truck t1 = new Truck();

	}

}
