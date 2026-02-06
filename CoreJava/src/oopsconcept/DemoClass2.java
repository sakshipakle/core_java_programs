package oopsconcept;

class Student
{
	static void name()
	{
		System.out.println("This is student Property");
	}
}

public class DemoClass2 {
	
	public void display()
	{
		System.out.println("This is user defined method");
	}
	
	static void goOut()
	{
		System.out.println("This is static method");
	}

	public static void main(String[] args) {
		DemoClass2 d=new DemoClass2();
		d.display();
		
		goOut();
		
		Student.name();
		
	}

}
