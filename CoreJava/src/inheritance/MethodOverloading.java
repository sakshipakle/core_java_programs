package inheritance;

class Calculate
{
	void add(int a, int b)
	{
		System.out.println("Addition of two Integer : "+(a+b));
	}
	void add(int a, int b, int c)
	{
		System.out.println("Addition of three integer : "+(a+b+c));
	}
	void add(double a, double b)
	{
		System.out.println("Addition of two double : "+(a+b));
	}
}


public class MethodOverloading {

	public static void main(String[] args) {
		Calculate c1 = new Calculate();
		c1.add(10, 20);
		c1.add(10, 20, 30);
		c1.add(100.00, 200.00);

	}

}
