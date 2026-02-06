package Staticdemo;

public class TestStaticBlock 
{
	static 
	{
		System.out.println("hello from static block");
	}

	public static void main(String[] args) {
		System.out.println("hello from main method");
	}

}
