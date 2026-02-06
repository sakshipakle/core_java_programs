package Constructor;

public class VerifyObject 
{
	public void info()
	{
		System.out.println(this);
	}

	public static void main(String[] args) {
		VerifyObject  v = new VerifyObject();//reference number
		System.out.println(v);
		v.info();
		
		VerifyObject  v1 = new VerifyObject();//reference number
		System.out.println(v1);
		v1.info();
		
		
          
	}

}
