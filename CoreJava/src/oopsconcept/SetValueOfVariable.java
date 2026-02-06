package oopsconcept;

class Human
{
	//data member
	String name;
	int age;
	
	public void displayInfo() // member function
	{
		System.out.println("name of human is "+name);
		System.out.println("name of human is "+age);
	}
}
public class SetValueOfVariable {

	public static void main(String[] args) {
		// create the object
		Human h=new Human();
		h.name="Prathamesh";
		h.age=23;
		
		h.displayInfo();//calling member function
		
		System.out.println(h.age);
		System.out.println(h.name);
		

	}

}
