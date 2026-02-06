package Staticdemo;

public class StaticVariableDemo 
{
	int count = 0;
	
	public StaticVariableDemo() 
	{
		count++;
		System.out.println(count);
	}

	public static void main(String[] args) {
		StaticVariableDemo s1 =new StaticVariableDemo();
		StaticVariableDemo s2=new StaticVariableDemo();
		StaticVariableDemo s3=new StaticVariableDemo();
	}

}
