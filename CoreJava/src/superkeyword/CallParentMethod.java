package superkeyword;

class Animal
{
	public void show()
	{
		System.out.println("this is parent class prop");
	}
}

class Tiger extends Animal
{
	public void display()
	{
		super.show();
		System.out.println("This is child prop");
	}
}

public class CallParentMethod {

	public static void main(String[] args) {
		Tiger t = new Tiger();
		t.display();


	}

}
