package threaddemo;

class DemoT implements Runnable
{
	public void run()
	{
		System.out.println("Thread Running");
	}
}

public class TestThreadingDemo 
{
      public static void main(String[] args) {
		Runnable r = new DemoT();	
		Thread t1 = new Thread(r, "My Thread1");
		t1.start();
		
		String s1 = t1.getName();
		System.out.println(s1);
 
	}

}
