package inheritance;

class Animal2
{
	String name="Generic Animal";
}

class Dog1 extends Animal2
{
	String name = "Marfi";
	public void printNAme()
	{
		System.out.println("child name : "+name);
		System.out.println("parent name : "+super.name);
	}
}

public class CallingParentClassObject {

	public static void main(String[] args) {
		Dog1 d = new Dog1();
		d.printNAme();

	}

}
