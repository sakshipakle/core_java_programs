package threaddemo;

class PrintDetails
{
	public static synchronized void printMessage(String s)
	{
		for(int i=1; i<=5; i++)
		{
			System.out.println("Good night...");
			System.out.println(s);
			try 
			{
				Thread.sleep(1000);
			} 
			catch (Exception e) 
			{
				System.out.println(e);
			}
		}
	}
}

class MyThread111 extends Thread
{
	PrintDetails d;
	String s;
	public MyThread111(PrintDetails d, String s)
	{
		this.d=d;
		this.s=s;
	}
	public void run()
	{
		d.printMessage(s);
	}
}

public class TestStaticSynchronization {

	public static void main(String[] args) {
		PrintDetails obj1 = new PrintDetails();
		PrintDetails obj2 = new PrintDetails();
		
		MyThread111 t111 = new MyThread111(obj2, "Sakshi");
		MyThread111 t222 = new MyThread111(obj2, "Prathamesh");
		
		t111.start();
		t222.start();
		
	}

}
