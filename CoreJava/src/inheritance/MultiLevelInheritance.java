package inheritance;

class Animal
{
	public void eat()
	{
		System.out.println("Animal is eating");
	}
}
class Mammal extends Animal
{
	public void walk()
	{
		System.out.println("Mammal is walking");
	}
}
class Dog extends Mammal
{
	public void bark()
	{
		System.out.println("Dog is barking");
	}
}

public class MultiLevelInheritance {

	public static void main(String[] args) {

		Dog d1 = new Dog();
		d1.eat();
		d1.walk();
		d1.bark();
	}

}
