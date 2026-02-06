package exceptionhandling;

public class ArrayIndex {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        try
        {
        	int a[]= {12, 34, 56, 78};
            System.out.println(a[6]);
        }
        catch (Exception e) {
			System.out.println("array index out of range");
		}
        System.out.println("rest of code");
	}

}
