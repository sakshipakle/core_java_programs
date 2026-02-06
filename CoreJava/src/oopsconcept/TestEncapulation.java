package oopsconcept;

class Student1
{
	private String name; // data hiding
	
	public void setName(String name)
	{
		this.name=name;    //set name method
	}
	
	public String getName()
	{
		return name;
	}
}

public class TestEncapulation {

	public static void main(String[] args) {
		Student1 s = new Student1();
		s.setName("Sakshi"); // set the name - setter
		System.out.println(s.getName());   // get the name getter
	}

}
