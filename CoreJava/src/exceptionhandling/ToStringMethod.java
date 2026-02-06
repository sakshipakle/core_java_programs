package exceptionhandling;

class Student
{
	int rollNo;
	String name;
	
	public Student(int rollNo, String name)
	{
		this.rollNo = rollNo;
		this.name = name;
	}
	
	/*public void show()
	{
		System.out.println("Roll number : "+rollNo);
		System.out.println("Name of std : "+name);
	}*/
	
	public String toString()
	{
		//return "student id : "+rollNo + ", Name : "+name;
		//String s = new String("id : " +rollNo +", name : "+name);
		//return s;
		return "id: ".concat(rollNo + " ").concat(", name : ").concat(name);
	}
}

public class ToStringMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s1 = new Student(101, "Sakshi");
		//s1.show();
		System.out.println(s1);
		

	}

}
