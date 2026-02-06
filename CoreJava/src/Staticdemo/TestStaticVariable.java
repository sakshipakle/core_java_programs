package Staticdemo;

public class TestStaticVariable 
{
	int id;
	String name;
	static String company ="ABC";
	
	public TestStaticVariable(int id, String name)
	{
		this.id=id;
		this.name=name;
	}
	public void show()
	{
		System.out.println("name of employee : "+name);
		System.out.println("id of employee : "+id);
		System.out.println("name of company : "+company);
	}

	public static void main(String[] args) {
		TestStaticVariable  t = new TestStaticVariable (101, "Siya");
		t.show();
		
		TestStaticVariable  t1 = new TestStaticVariable (102, "priya");
		t1.show();
		

	}

}
