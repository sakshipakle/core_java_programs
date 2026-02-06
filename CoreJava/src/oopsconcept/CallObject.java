package oopsconcept;

class A
{
	int age;
	String name;
	
	public void show()
	{
		System.out.println("Print Age: "+age);
		System.out.println("Print Name: "+name);
	}
}

public class CallObject {

	public static void main(String[] args) {
		A a1= new A();
		a1.show();
		
		a1.age=10;
		a1.name="Sakshi";
		a1.show();
		
		
	}

}
