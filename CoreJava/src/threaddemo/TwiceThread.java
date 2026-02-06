package threaddemo;

public class TwiceThread extends Thread
{
	public void run()
	{
		System.out.println("");
	}

	public static void main(String[] args) {
	TwiceThread t = new TwiceThread();
	t.start();
		

	}

}
