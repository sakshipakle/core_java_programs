package Staticdemo;

class calculate
{
	static int cube(int c)
	{
		return c*c*c;
	}
}

public class TestStaticMethod2 {

	public static void main(String[] args) {
		int res = calculate.cube(5);
		System.out.println(res);

	}

}
