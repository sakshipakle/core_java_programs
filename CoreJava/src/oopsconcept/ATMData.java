package oopsconcept;

class ATMAccount
{
	private int pin;
	private double balance;
	
	public void setPin(int pin)
	{
		this.pin = pin;
	}
	
	public double getBalance(int enteredPin)
	{
		if(this.pin == enteredPin)
		{
			return balance;
		}
		else
		{
			System.out.println("Incorrect Pin!");
			return 0;  // invalid response
		}
		
	}
	public void credited(int enteredPin, double amount)
	{
		if(enteredPin == pin)
		{
			balance = balance + amount;
			System.out.println("credited : "+amount);
		}
		else
		{
			System.out.println("Wrong Pin");
		}
	}
	
	public void Withdrow(int enteredPin, double amount)
	{
		if(enteredPin == pin)
		{
			balance = balance - amount;
			System.out.println("Withdrow : "+amount);
		}
		else
		{
			System.out.println("Wrong Pin");
		}
	}
}

public class ATMData {

	public static void main(String[] args) {
		ATMAccount a = new ATMAccount();
		a.setPin(1326);   // setting the pin
		a.credited(1326, 5000); // deposited / credited
		a.Withdrow(1326, 1000);  // withdrow
		
		System.out.println("Balance is : "+a.getBalance(1326)); // check balance

	}

}
