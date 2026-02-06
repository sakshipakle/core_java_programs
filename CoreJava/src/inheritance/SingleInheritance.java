package inheritance;

class Person
{
	public void showName()
	{
		System.out.println("Name: Sakshi Pakle");
	}
}
class Employee extends Person
{
	public void showJob()
	{
		System.out.println("Job: Software Developer");
	}
}

public class SingleInheritance {

	public static void main(String[] args) {
		Employee e1 = new Employee();
		e1.showName();
		e1.showJob();
		
	}

}
