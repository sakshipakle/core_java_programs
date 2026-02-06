package threaddemo;

import threaddemo.Table.MyThread1;
import threaddemo.Table.MyThread2;

class Table
{
	synchronized public void printTable(int n)
	{
		for(int i=1; i<=5; i++)
		{
			System.out.println(n*i);
			try 
			{
				Thread.sleep(500);
			} 
			catch (Exception e) 
			{
				System.out.println(e);
			}
			
	}
}
	
class MyThread1 extends Thread
{
	Table t;
	public MyThread1(Table t) 
	{
		this.t=t;
	}
	public void run()
	{
		t.printTable(5);
	}
}
class MyThread2 extends Thread
{
	Table t;
	public MyThread2(Table t) 
	{
		this.t=t;
	}
	public void run()
	{
		t.printTable(100);
	}
}
}
public class TestSychronization {

	public static void main(String[] args) 
	{
		Table obj = new Table();

		Table.MyThread1 t1 = obj.new MyThread1(obj);
		Table.MyThread2 t2 = obj.new MyThread2(obj);

		t1.start();
		t2.start();
	}

}
