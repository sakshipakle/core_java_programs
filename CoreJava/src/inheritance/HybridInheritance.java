package inheritance;

interface Printable
{
	public void print();
}
interface Scannable
{
	public void scan();
}

class Machine
{
	public void powerOn()
	{
		System.out.println("Machine is powered on");
	}
}
class Printer extends Machine implements Printable, Scannable
{
	public void print()
	{
		System.out.println("Printing documents");
	}
	public void scan()
	{
		System.out.println("Scanning documents");
	}
	public void status()
	{
		System.out.println("Printer is ready");
	}
}
public class HybridInheritance {

	public static void main(String[] args) {
		Printer p=new Printer();
		p.powerOn();
		p.print();
		p.scan();
		p.status();
	}

}
