package testabstraction;

abstract class Bank
{
	abstract int intrestRate();
}

class SBI extends Bank
{
	int intrestRate()
	{
		return 5;
	}
}

class Axis extends Bank
{
	int intrestRate()
	{
		return 8;
	}
}

class HDFC extends Bank
{
	int intrestRate()
	{
		return 9;
	}
}
public class TestIntrest {

	public static void main(String[] args) {
		Bank b;
		
		b = new SBI();
		System.out.println("Rate of intrest : "+b.intrestRate() +"%");
		
		b = new Axis();
		System.out.println("Rate of intrest : "+b.intrestRate() +"%");

		b = new HDFC();
		System.out.println("Rate of intrest : "+b.intrestRate() +"%");


	}

}
