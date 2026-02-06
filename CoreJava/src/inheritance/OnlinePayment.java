package inheritance;

interface Payment
{
	public void paymentProcess(double amount);
}
interface Notification
{
	public void sendNotification(String msg);
}
class OnlineOrder implements Payment, Notification
{
	public void paymentProcess(double amount)
	{
		System.out.println("payment of" +amount +"payment successfully");
	}
	public void sendNotification(String msg)
	{
		System.out.println("Notification sent: "+msg);
	}
}
public class OnlinePayment {

	public static void main(String[] args) {
		OnlineOrder order=new OnlineOrder();
		order.paymentProcess(1500.00);
		order.sendNotification("order has been placed");
		order.sendNotification("Payment has been successfully");
		

	}

}
