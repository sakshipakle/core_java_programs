package Constructor;

class Busticket
{
	String passengerName;
	String destination;
	int ticketno;
	
	public Busticket(String passengerName, String destination, int ticketno )
	{
		this.passengerName=passengerName;
		this.destination=destination;
		this.ticketno=ticketno;
		
	}
	public void display()
	{
		System.out.println("passenger : " +passengerName);
		System.out.println("destination : " +destination);
		System.out.println("id : "+ ticketno);
	}
	
}

public class Parameterized {

	public static void main(String[] args) {
		Busticket b = new Busticket("Sakshi","Pune", 101);
		b.display();
		
		/*System.out.println("passenger : "+b.passengerName);
		System.out.println("destination : "+b.destination);
		System.out.println("id : "+b.ticketno);*/
		
		
		

	}

}
