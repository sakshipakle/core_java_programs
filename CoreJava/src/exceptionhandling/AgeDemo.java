package exceptionhandling;

// Custom Exception
class InvalidAgeException extends Exception
{
    public InvalidAgeException(String msg)
    {
        super(msg);
    }
}

public class AgeDemo
{
    static void checkAge(int age) throws InvalidAgeException
    {
        if (age < 18)
        {
            throw new InvalidAgeException("Age must be 18 or above");
        }
        else
        {
            System.out.println("Valid age : " + age);
        }
    }

    public static void main(String[] args)
    {
        try
        {
            checkAge(20);   // change to 15 to see exception
        }
        catch (InvalidAgeException e)
        {
            System.out.println(e.getMessage());
        }
    }
}
