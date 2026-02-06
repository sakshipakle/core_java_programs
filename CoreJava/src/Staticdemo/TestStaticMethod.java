package Staticdemo;

public class TestStaticMethod 
{
	public static void show()
	{
		System.out.println("show method");
	}

	public static void display()
	{
		System.out.println("static method");
	}

	public static void main(String[] args) {
		
		display();
         show();
	}

}
