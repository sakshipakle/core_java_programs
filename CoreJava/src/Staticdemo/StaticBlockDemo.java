package Staticdemo;

public class StaticBlockDemo 
{
	int a;
	static int b;
	
	
	public StaticBlockDemo() 
	{
		
	}
	
	static
	{
		b=10;
		System.out.println("static block executed");
	}
	
	public void show()
	{
		System.out.println("value of a : "+a);
		System.out.println("value of b : "+b);
	}

	public static void main(String[] args) {
		System.out.println("main method executed");
		
		StaticBlockDemo s = new StaticBlockDemo();
		s.show();
		s.a=20;
	}

}
