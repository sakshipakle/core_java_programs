package threaddemo;

public class ThreadLifeCycle extends Thread 
{
	public void run()
	{
		System.out.println("Running state :"+Thread.currentThread().getState());
		
		System.out.println("Waiting state");
	}

	public static void main(String[] args) 
	{
		ThreadLifeCycle t = new ThreadLifeCycle();
		
		System.out.println("Born State :"+t.getState());
		
		t.start();
		
        System.out.println("Ready to execute State :"+t.getState());
        
		System.out.println("Execution State :"+t.getState());
		
		System.out.println("Dead State :"+t.getState());

	}

}
