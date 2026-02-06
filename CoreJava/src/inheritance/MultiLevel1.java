package inheritance;

class Vechical
{
	public void start()
	{
		System.out.println("Vechicle is Starting");
	}
}
class bike extends Vechical
{
	public void stop()
	{
		System.out.println("bike is stopping");
	}
}
class car extends bike
{
	public void playMusic()
	{
		System.out.println("car is playing Music");
	}
}


public class MultiLevel1 {

	public static void main(String[] args) {
		car c= new car();
		c.start();
		c.stop();
		c.playMusic();

	}

}
