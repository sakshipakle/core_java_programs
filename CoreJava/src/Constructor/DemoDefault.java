package Constructor;

class Student
{
	String name;
	int age;
	
	Student()
	{
		name="Sakshi";
		age=22;
		System.out.println("default constructor called");
	}
}

public class DemoDefault {

	public static void main(String[] args) {
		Student s = new Student();
		System.out.println(s.name);
		System.out.println(s.age);
		

	}

}
