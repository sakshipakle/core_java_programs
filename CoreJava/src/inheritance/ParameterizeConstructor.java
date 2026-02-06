package inheritance;

class Employee1
{
	int id;
	String name;
	double marks;
	
	public Employee1(int i, String n, double m)
	{
		id = i;
		name = n;
		marks = m;
		
	}
	
	public void display()
	{
		System.out.println("ID : "+id +" "+"Name : "+name +" "+"marks : "+marks );
	}
}

public class ParameterizeConstructor {

	public static void main(String[] args) {
		Employee1 e = new Employee1 (101, "Sakshi", 80.00);
		
		e.display();
		
	}

}
