package Constructor;

class Sample
{
	int id;
	String name;
	
	public Sample(int id, String name)
	{
		this.id=id;
		this.name=name;
	}
	public void display(Sample obj)
	{
		System.out.println("Display method executed");
		System.out.println("Id : "+id +" "+"Name : "+name);
	}
	public void show()
	{
		System.out.println("Show method executed");
		display(this);
	}
	public void info()
	{
		System.out.println("info method executed");
		display(this);
	}
}

public class PassMethodArgument {

	public static void main(String[] args) {
		Sample s = new Sample(101, "Sakshi");
		s.show();
		
		Sample s2 = new Sample(102, "pratham");
		s2.info();

	}

}
