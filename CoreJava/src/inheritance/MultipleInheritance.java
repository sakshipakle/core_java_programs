package inheritance;

interface PhoneDemo
{
	public void MakeCall();
}
interface Internet
{
	public void Browse();
}

class SmartPhone implements PhoneDemo, Internet
{
	public void MakeCall()
	{
		System.out.println("Phone is making a call");
	}
	public void Browse()
	{
		System.out.println("Browsing a internet");
	}
}

public class MultipleInheritance {

    public static void main(String[] args) {

    	SmartPhone sp = new SmartPhone();
    	sp.MakeCall();
    	sp.Browse();
    
    }
}
