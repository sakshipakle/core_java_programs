package innerclass;

class Action
{
	private String name = "Sakshi";
	
	public void display()
	{
		System.out.println("Name is "+name);
	}
	class Replay
	{
		public void print()
		{
			System.out.println("Name is inner class "+name);
		}
	}
}

public class DemoMemberInner {

	public static void main(String[] args) {
		Action a = new Action();
		a.display();
		
		Action.Replay r = a.new Replay();
		r.print();

	}

}
