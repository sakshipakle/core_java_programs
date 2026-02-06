package wrapperclass;

public class TestConversion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String n = "123";
		
		int a = Integer.parseInt(n);
		
		double d = Double.parseDouble(n);
		System.out.println(d);
		System.out.println(a);
		
		int x = 10;
		String s = Integer.toString(x);
		System.out.println(x);

	}

}
