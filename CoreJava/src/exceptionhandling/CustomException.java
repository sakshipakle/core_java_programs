package exceptionhandling;

class SakshiException extends Exception
{
	public SakshiException(String msg)
	{
		super(msg);
	}
}

public class CustomException {

	public static void main(String[] args) {
		try {
			throw new SakshiException("own exception");
		} catch (Exception e) {
			System.out.println(e);
		}
	}

}
