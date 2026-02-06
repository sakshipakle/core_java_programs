package exceptionhandling;

// Custom Exception
class NegativeNumberException extends Exception
{
    public NegativeNumberException(String message)
    {
        super(message);
    }
}

public class NegativeNumberDemo
{
    static void checkNumber(int number) throws NegativeNumberException
    {
        if (number < 0)
        {
            throw new NegativeNumberException("Negative number is not allowed");
        }
        else
        {
            System.out.println("Valid number: " + number);
        }
    }

    public static void main(String[] args)
    {
        try
        {
            checkNumber(-13);   // change to 10 to see valid case
        }
        catch (NegativeNumberException e)
        {
            System.out.println(e.getMessage());
        }
    }
}
