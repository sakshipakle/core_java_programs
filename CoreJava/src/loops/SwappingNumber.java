package loops;

public class SwappingNumber {

	public static void main(String[] args) {
		
		int a = 10;
		int b = 20;

		System.out.println("Using 3rd variable");
		System.out.println("Before Swapping: a = " + a + ", b = " + b);

		int temp = a;
		a = b;
		b = temp;

		System.out.println("After Swapping: a = " + a + ", b = " + b);

		a = 10;
		b = 20;
		
		System.out.println();
		System.out.println("Without using 3rd variable");
		System.out.println("Before Swapping: a = " + a + ", b = " + b);

		a = a + b;
		b = a - b;
		a = a - b;

		System.out.println("After Swapping: a = " + a + ", b = " + b);
	}
}
