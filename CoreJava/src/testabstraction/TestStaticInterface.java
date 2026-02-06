package testabstraction;

interface Drawable
{
	public void drow();
	
	/*static int cube(int a)
	{
		return a*a*a;
	}*/
	static int a=10;
	static void cube1()
	{
		int res = a*a*a;
		System.out.println(res);
	}
}

class Rectangle implements Drawable
{
	public void drow()
	{
		System.out.println("drawing rectangle");
	}
}

public class TestStaticInterface {

	public static void main(String[] args) {
		Drawable d = new Rectangle();
		d.drow();
		
		
		Drawable.cube1();

	}

}
