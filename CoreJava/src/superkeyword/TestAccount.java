package superkeyword;

class BankAccount
{
	String bankName = "State bank of india";
	
	public BankAccount() 
	{
		System.out.println("Bank Account constructor called");
	}
	
	public void displayAccountType()
	{
		System.out.println("Account type : General bank account");
	}
}

class SavingAccount extends BankAccount
{
	String bankName = "HDFC";
	public SavingAccount()
	{
		System.out.println("Saving account constructor called");
	}
	
	public void displayDetails()
	{
		System.out.println("Child Bank name : "+bankName);
		System.out.println("parent Bank name : "+super.bankName);
	}
}

public class TestAccount {

	public static void main(String[] args) {
		SavingAccount s = new SavingAccount();
		s.displayDetails();

	}

}
