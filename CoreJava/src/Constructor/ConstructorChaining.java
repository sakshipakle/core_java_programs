package Constructor;

class TestStudent
{
	int rollno;
	String name, course;
	float fee;
	
	public TestStudent(int rollno, String name)
	{
		this.rollno=rollno;
		this.name=name;
	}
	public TestStudent(int rollno, String name, String course)
	{
		this(rollno, name);
		this.course=course;
	}
	
	public TestStudent(int rollno, String name, String course, float fee)
	{
		this(rollno, name, course);//reusing the constructor or constructor chaining
		this.fee=fee;
	}
	public void display()
	{
		System.out.println("roll number : "+rollno);
		System.out.println("std name : "+name);
		System.out.println("course name : "+course);
		System.out.println("course fee : "+fee);
	}
}

public class ConstructorChaining {

	public static void main(String[] args) {
		TestStudent t = new TestStudent(101, "priya", "MBA");
		t.display();
		
		/*TestStudent t1 = new TestStudent(102, "riya", "MBA",30000);
		t1.display();
		
		TestStudent t2 = new TestStudent(103, "siya");
		t2.display();*/

	}

}
