package Encapulation;

public class Student 
{
	private String name;
	private int Rollno;
	private int age;
	private void setName(String name)
	{
		this.name=name;
	}
	private String getname()
	{
		return name;
	}
	private void setRollno(int Rollno)
	{
		this.Rollno=Rollno;
	}
	private int getRollno()
	{
		return Rollno;
	}
	private void setage(int age)
	{
		this.age=age;
	}
	private int getage()
	{
		return age;
	}
	public void display()
	{
		System.out.println("Name is : "+name+"\nAge : "+age+"\nRoll : "+Rollno);
	}

	public static void main(String[] args) {
		
		Student s = new Student();
		s.setName("Sakshi");
		s.setage(23);
		s.setRollno(1326);
		

	}

}
