package oopsconcept;

class Person
{
	public void walk()
	{
		System.out.println("Person is walking");
	}
}

class Person1
{
	public void eat()
	{
		System.out.println("Person is eating");
	}
}

public class DemoClass {

	public static void main(String[] args) {
		Person p1=new Person();
		p1.walk();
       
		Person p2=new Person();
		Person p3=new Person();
		Person p4=new Person();
		Person p5=new Person();
		
		p2.walk();
		p3.walk();
		p4.walk();
		p5.walk();
		
		Person1 p=new Person1();
		p.eat();
	}

}
