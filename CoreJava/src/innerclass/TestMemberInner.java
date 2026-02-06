package innerclass;

class OuterClass
{
	int x = 100; // outerclass variable
	
	class InnerClass
	{
		public void innerMethod()
		{
			System.out.println("value from outer class : "+x);
		}
	}
}

public class TestMemberInner {

	public static void main(String[] args) {
		OuterClass oc = new OuterClass();
		
		// upcasting
		OuterClass.InnerClass inner = oc.new InnerClass();
		inner.innerMethod();

	}

}
