package finalkeyword;

class Bank
{
	final void processTransaction()
	{
		System.out.println("Processing Bank Transaction");
	}
}

public class DemoFinalMethod extends Bank
{
	public void payBill()
	{
		System.out.println("calling from final method");
	}

	public static void main(String[] args) {
		DemoFinalMethod d = new DemoFinalMethod();
		d.payBill();
		d.processTransaction();

	}

}
